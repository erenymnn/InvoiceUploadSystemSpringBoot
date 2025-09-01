package com.erenyaman.Service.impl;

import com.erenyaman.Repository.CustomersRepository;
import com.erenyaman.Repository.InvoicesRepository;
import com.erenyaman.Service.IInvoicesService;
import com.erenyaman.dto.DtoCustomer;
import com.erenyaman.dto.DtoInvoiceItems;
import com.erenyaman.dto.DtoInvoices;
import com.erenyaman.dto.DtoInvoicesIU;
import com.erenyaman.entites.Customers;
import com.erenyaman.entites.InvoiceItems;
import com.erenyaman.entites.Invoices;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InvoicesServiceImpl  implements IInvoicesService {

    @Autowired
    private InvoicesRepository invoicesRepository;


    @Override
    public DtoInvoices saveInvoice(DtoInvoicesIU invoicesIU) {
        DtoInvoices dtoInvoices = new DtoInvoices();
        Invoices invoices = new Invoices();
        BeanUtils.copyProperties(invoicesIU,invoices);
        invoices.setTotalBeforediscount(invoices.getTotalBeforediscount());
        invoices.setTotalAfterdiscount(invoices.getTotalBeforediscount() - invoices.getDiscount());
           Invoices dbInvoice =invoicesRepository.save(invoices);
            BeanUtils.copyProperties(dbInvoice,dtoInvoices);


           return dtoInvoices ;


    }


    @Override
    public List<DtoInvoices> getAllInvoices() {
        List<DtoInvoices> dtoList = new ArrayList<>();

        List<Invoices> invoicesList = invoicesRepository.findAllInvoices();
        for (Invoices invoices : invoicesList) {
            DtoInvoices dtoInvoices = new DtoInvoices();
            BeanUtils.copyProperties(invoices,dtoInvoices);
            dtoList.add(dtoInvoices);

        }
        return dtoList;
    }


    @Override
    public DtoInvoices getInvoiceById(Integer id) {
        DtoInvoices dtoInvoices = new DtoInvoices();

        Optional<Invoices> optional = invoicesRepository.findById(id);

        if(optional.isEmpty()) {
            return null;
        }
        Invoices dbInvoice = optional.get();

        BeanUtils.copyProperties(dbInvoice, dtoInvoices);


        if(dbInvoice.getInvoiceItems() != null && !dbInvoice.getInvoiceItems().isEmpty()) {
            for(InvoiceItems item : dbInvoice.getInvoiceItems()) {
                DtoInvoiceItems dtoItem = new DtoInvoiceItems();
                BeanUtils.copyProperties(item, dtoItem);

         //       dtoInvoices.get().add(dtoItem);
            }
        }


        return dtoInvoices;
    }

    @Override
    public void deleteInvoice(Integer id) {
        Optional<Invoices> optional = invoicesRepository.findById(id);
        if(optional.isPresent()) {
            Invoices invoices = optional.get();
            invoicesRepository.delete(invoices);
        }
    }

    @Override
    public DtoInvoices updateInvoice(Integer id, DtoInvoicesIU dtoInvoicesIU) {
       DtoInvoices dtoInvoices = new DtoInvoices();
       Optional<Invoices> optional = invoicesRepository.findById(id);
       if(optional.isPresent()) {
           Invoices dbInvoice = optional.get();

           dbInvoice.setInvoice(dtoInvoicesIU.getInvoice());
           dbInvoice.setSeries(dtoInvoicesIU.getSeries());
           dbInvoice.setDiscount(dtoInvoicesIU.getDiscount());
           dbInvoice.setTotalBeforediscount(dtoInvoicesIU.getTotalBeforediscount());
           dbInvoice.setTotalAfterdiscount(dbInvoice.getTotalBeforediscount() - dbInvoice.getDiscount());
           dbInvoice.setTotalAfterdiscount(dtoInvoicesIU.getTotalBeforediscount());



           Invoices updatedInvoice = invoicesRepository.save(dbInvoice);

           BeanUtils.copyProperties(updatedInvoice,dtoInvoices);
           return dtoInvoices ;
       }
       return null;
    }

}
