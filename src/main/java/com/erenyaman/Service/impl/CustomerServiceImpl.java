package com.erenyaman.Service.impl;

import com.erenyaman.Repository.CustomersRepository;
import com.erenyaman.Service.ICustomerService;
import com.erenyaman.dto.DtoCustomer;
import com.erenyaman.dto.DtoCustomerIU;
import com.erenyaman.dto.DtoInvoices;
import com.erenyaman.entites.Customers;
import com.erenyaman.entites.Invoices;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements ICustomerService {

    @Autowired
    private CustomersRepository customersRepository;

    @Override
    public List<DtoCustomer> getAllCustomers() {
        List<DtoCustomer> dtoCustomerList = new ArrayList<>();

        List<Customers> customersList = customersRepository.findAll();

        for(Customers customers : customersList){
            DtoCustomer dtoCustomer = new DtoCustomer();
            BeanUtils.copyProperties(customers, dtoCustomer);
            dtoCustomerList.add(dtoCustomer);
        }
        return dtoCustomerList;
    }

    @Override
    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
        DtoCustomer response=new DtoCustomer();
        Customers customers=new Customers();
        BeanUtils.copyProperties(dtoCustomerIU, customers);

        Customers dbCustomer= customersRepository.save(customers);
        BeanUtils.copyProperties(dbCustomer, response);

        return response;
    }

    @Override
    public DtoCustomer getCustomerById(int id) {

        DtoCustomer dtoCustomer=new DtoCustomer();
        Optional<Customers> optional=customersRepository.findById(id);
        if(optional.isEmpty()){
            return  null;
        }
        Customers dbcustomer=optional.get();
        BeanUtils.copyProperties(dbcustomer,dtoCustomer);

        if(dbcustomer.getInvoices()!=null && !dbcustomer.getInvoices().isEmpty()){
            for(Invoices invoices : dbcustomer.getInvoices()){
                DtoInvoices dtoInvoices=new DtoInvoices();
                BeanUtils.copyProperties(invoices, dtoInvoices);

                dtoCustomer.getInvoices().add(dtoInvoices);
            }

        }
        return  dtoCustomer;
    }

    @Override
    public DtoCustomer updateCustomer(Integer id, DtoCustomerIU dtoCustomerIU) {
        DtoCustomer dtoCustomer=new DtoCustomer();
        Optional<Customers> optional=customersRepository.findById(id);
        if(optional.isPresent()){
            Customers dbCustomer=optional.get();

            dbCustomer.setFirst_name(dtoCustomerIU.getFirst_name());
            dbCustomer.setLast_name(dtoCustomerIU.getLast_name());
            dbCustomer.setTckn(dtoCustomerIU.getTckn());

            Customers  updatedCustomer=customersRepository.save(dbCustomer);

            BeanUtils.copyProperties(updatedCustomer,dtoCustomer);
            return dtoCustomer;

        }
        return null;

    }

    @Override
    public void deleteCustomer(Integer id) {
      DtoCustomer dtoCustomer=getCustomerById(id);
      Optional<Customers> optional=customersRepository.findById(id);
      if(optional.isPresent()){
          customersRepository.delete(optional.get());
      }

    }


}
