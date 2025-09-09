package com.erenyaman.Service.impl;

import com.erenyaman.Exception.BusinessException;
import com.erenyaman.Exception.ErrorCode;
import com.erenyaman.Repository.CustomersRepository;
import com.erenyaman.Service.ICustomerService;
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
public class CustomerServiceImpl implements ICustomerService {

    @Autowired
    private CustomersRepository customersRepository; // veritabanına erişim

    @Override
    public List<DtoCustomer> getAllCustomers() {
        List<DtoCustomer> dtoCustomerList = new ArrayList<>();
        List<Customers> customersList = customersRepository.findAll();

        for (Customers customer : customersList) {
            DtoCustomer dtoCustomer = new DtoCustomer();
            BeanUtils.copyProperties(customer, dtoCustomer);
            // invoices alanı her zaman boş liste ile başlat
            dtoCustomer.setInvoices(new ArrayList<>());
            dtoCustomerList.add(dtoCustomer);
        }

        return dtoCustomerList;
    }

    @Override
    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
        Optional<Customers> optional = customersRepository.findByTckn(dtoCustomerIU.getTckn());
        if (optional.isPresent()) {
            throw new BusinessException(ErrorCode.CUSTOMER_ALREADY_EXISTS);
        }

        Customers customer = new Customers();
        BeanUtils.copyProperties(dtoCustomerIU, customer);

        Customers dbCustomer = customersRepository.save(customer);

        DtoCustomer response = new DtoCustomer();
        BeanUtils.copyProperties(dbCustomer, response);
        response.setInvoices(new ArrayList<>()); // boş liste

        return response;
    }

    @Override
    public DtoCustomer getCustomerByTckn(String tckn) {
        Optional<Customers> optional = customersRepository.findByTckn(tckn);
        if (optional.isEmpty()) {
            throw new BusinessException(ErrorCode.CUSTOMER_NOT_FOUND);
        }

        Customers dbCustomer = optional.get();
        DtoCustomer dtoCustomer = new DtoCustomer();
        BeanUtils.copyProperties(dbCustomer, dtoCustomer);
        dtoCustomer.setInvoices(new ArrayList<>()); // mutlaka başlat

        if (dbCustomer.getInvoices() != null) {
            for (Invoices invoice : dbCustomer.getInvoices()) {
                DtoInvoices dtoInvoice = new DtoInvoices();
                BeanUtils.copyProperties(invoice, dtoInvoice);
                dtoInvoice.setInvoiceItems(new ArrayList<>()); // başlat

                if (invoice.getInvoiceItems() != null) {
                    for (InvoiceItems item : invoice.getInvoiceItems()) {
                        DtoInvoiceItems dtoItem = new DtoInvoiceItems();
                        BeanUtils.copyProperties(item, dtoItem);

                        // item alanını liste olarak set et
                        if (item.getItem() != null) {
                            DtoItems dtoProduct = new DtoItems();
                            BeanUtils.copyProperties(item.getItem(), dtoProduct);
                            dtoItem.setItem(new ArrayList<>(List.of(dtoProduct)));
                        } else {
                            dtoItem.setItem(new ArrayList<>()); // boş liste
                        }

                        dtoInvoice.getInvoiceItems().add(dtoItem);
                    }
                }

                dtoCustomer.getInvoices().add(dtoInvoice);
            }
        }

        return dtoCustomer;
    }

    @Override
    public DtoCustomer updateCustomerByTckn(String tckn, DtoCustomerIU dtoCustomerIU) {
        Optional<Customers> optional = customersRepository.findByTckn(tckn);
        if (optional.isEmpty()) {
            throw new BusinessException(ErrorCode.CUSTOMER_UPDATE_NOT_FOUND);
        }

        Customers dbCustomer = optional.get();
        dbCustomer.setFirst_name(dtoCustomerIU.getFirst_name());
        dbCustomer.setLast_name(dtoCustomerIU.getLast_name());
        dbCustomer.setTckn(dtoCustomerIU.getTckn());

        Customers updatedCustomer = customersRepository.save(dbCustomer);

        DtoCustomer dtoCustomer = new DtoCustomer();
        BeanUtils.copyProperties(updatedCustomer, dtoCustomer);
        dtoCustomer.setInvoices(new ArrayList<>()); // başlat
        return dtoCustomer;
    }

    @Override
    public void deleteCustomerByTckn(String tckn) {
        Optional<Customers> optional = customersRepository.findByTckn(tckn);

        if (optional.isPresent()) {
            Customers customerToDelete = optional.get();
            customersRepository.delete(customerToDelete);
        } else {
            throw new BusinessException(ErrorCode.CUSTOMER_DELETE_NOT_FOUND);
        }
    }
}
