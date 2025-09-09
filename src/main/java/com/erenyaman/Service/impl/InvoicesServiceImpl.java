package com.erenyaman.Service.impl;

import com.erenyaman.Exception.BusinessException;
import com.erenyaman.Exception.ErrorCode;
import com.erenyaman.Repository.CustomersRepository;
import com.erenyaman.Repository.InvoicesRepository;
import com.erenyaman.Service.IInvoicesService;
import com.erenyaman.Dto.*;
import com.erenyaman.Entites.Customers;
import com.erenyaman.Entites.InvoiceItems;
import com.erenyaman.Entites.Invoices;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InvoicesServiceImpl implements IInvoicesService {

    @Autowired
    private InvoicesRepository invoicesRepository;

    @Autowired
    private CustomersRepository customersRepository;

    @Override
    public DtoInvoices saveInvoice(DtoInvoicesIU invoicesIU) {
        // Önce customer bulunuyor
        Optional<Customers> optionalCustomer = customersRepository.findByTckn(invoicesIU.getCustomerTckn());
        if (optionalCustomer.isEmpty()) {
            throw new BusinessException(ErrorCode.INVOICE_CUSTOMER_NOT_FOUND);
        }

        Customers customer = optionalCustomer.get();

        Invoices invoices = new Invoices();
        BeanUtils.copyProperties(invoicesIU, invoices);

        // Customer entity’sini set et
        invoices.setCustomer(customer);

        invoices.setTotalAfterdiscount(invoices.getTotalBeforediscount() - invoices.getDiscount());
        invoices.setInvoiceItems(new ArrayList<>());

        Invoices dbInvoice = invoicesRepository.save(invoices);

        DtoInvoices dtoInvoices = new DtoInvoices();
        BeanUtils.copyProperties(dbInvoice, dtoInvoices);
        dtoInvoices.setInvoiceItems(new ArrayList<>());

        return dtoInvoices;
    }

    @Override
    public List<DtoInvoices> getAllInvoices() {
        List<Invoices> invoicesList = invoicesRepository.findAll();
        List<DtoInvoices> dtoList = new ArrayList<>();

        for (Invoices invoice : invoicesList) {
            DtoInvoices dtoInvoices = new DtoInvoices();
            BeanUtils.copyProperties(invoice, dtoInvoices);

            // JSON’da invoiceItems boş list
            dtoInvoices.setInvoiceItems(new ArrayList<>());
            dtoList.add(dtoInvoices);
        }

        return dtoList; // boş liste dönebilir → hata fırlatma yok
    }

    @Override
    public DtoInvoices updateInvoice(String series, DtoInvoicesIU dtoInvoicesIU) {
        Optional<Invoices> optional = invoicesRepository.findBySeries(series);

        if (optional.isEmpty()) {
            throw new BusinessException(ErrorCode.INVOICE_NOT_FOUND);
        }

        Invoices dbInvoice = optional.get();
        dbInvoice.setInvoice(dtoInvoicesIU.getInvoice());
        dbInvoice.setSeries(dtoInvoicesIU.getSeries());
        dbInvoice.setDiscount(dtoInvoicesIU.getDiscount());
        dbInvoice.setTotalBeforediscount(dtoInvoicesIU.getTotalBeforediscount());
        dbInvoice.setTotalAfterdiscount(dbInvoice.getTotalBeforediscount() - dbInvoice.getDiscount());

        Invoices updatedInvoice = invoicesRepository.save(dbInvoice);

        DtoInvoices dtoInvoices = new DtoInvoices();
        BeanUtils.copyProperties(updatedInvoice, dtoInvoices);
        dtoInvoices.setInvoiceItems(new ArrayList<>());
        return dtoInvoices;
    }

    @Override
    public void deleteInvoice(String series) {
        Optional<Invoices> optionalInvoice = invoicesRepository.findBySeries(series);
        if (optionalInvoice.isEmpty()) {
            throw new BusinessException(ErrorCode.INVOICE_DELETE_NOT_FOUND);
        }

        invoicesRepository.delete(optionalInvoice.get());
    }

    @Override
    public List<DtoInvoices> getInvoicesByCustomerTckn(String tckn) {
        Optional<Customers> optionalCustomer = customersRepository.findByTckn(tckn);
        if (optionalCustomer.isEmpty()) {
            // müşteri bulunamadıysa boş liste dönüyoruz
            return new ArrayList<>();
        }

        Customers customer = optionalCustomer.get();
        List<Invoices> invoicesList = customer.getInvoices();
        if (invoicesList == null || invoicesList.isEmpty()) {
            return new ArrayList<>();
        }

        List<DtoInvoices> dtoList = new ArrayList<>();

        for (Invoices invoice : invoicesList) {
            DtoInvoices dtoInvoice = new DtoInvoices();
            BeanUtils.copyProperties(invoice, dtoInvoice);

            // Detayda invoiceItems dolu
            List<DtoInvoiceItems> dtoItems = new ArrayList<>();
            if (invoice.getInvoiceItems() != null) {
                for (InvoiceItems item : invoice.getInvoiceItems()) {
                    DtoInvoiceItems dtoItem = new DtoInvoiceItems();
                    dtoItem.setId(item.getId());
                    dtoItem.setProductQuantity(item.getProductQuantity());
                    dtoItem.setProductTotalPrice(item.getProductTotalPrice());

                    // item dolu ise DTO’ya set et
                    if (item.getItem() != null) {
                        DtoItems dtoProduct = new DtoItems();
                        dtoProduct.setId(item.getItem().getId());
                        dtoProduct.setName(item.getItem().getName());
                        dtoProduct.setPrice(item.getItem().getPrice());
                        dtoItem.setItem(List.of(dtoProduct));
                    } else {
                        dtoItem.setItem(new ArrayList<>());
                    }

                    dtoItems.add(dtoItem);
                }
            }
            dtoInvoice.setInvoiceItems(dtoItems);

            dtoList.add(dtoInvoice);
        }

        return dtoList;
    }
}
