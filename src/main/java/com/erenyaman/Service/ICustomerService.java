package com.erenyaman.Service;

import com.erenyaman.dto.DtoCustomer;
import com.erenyaman.dto.DtoCustomerIU;

import java.util.List;

public interface ICustomerService {

    public List<DtoCustomer> getAllCustomers();

    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);

    public DtoCustomer getCustomerById(int id);

    public DtoCustomer updateCustomer(Integer id,DtoCustomerIU dtoCustomerIU);

    public void deleteCustomer(Integer id);
}
