package com.erenyaman.Controller;

import com.erenyaman.dto.DtoCustomer;
import com.erenyaman.dto.DtoCustomerIU;

import java.util.List;

public interface ICustomerController {

    public List<DtoCustomer> getAllCustomers();

    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);

    public DtoCustomer getCustomerById(Integer id);

    public DtoCustomer updateCustomer(Integer id,DtoCustomerIU dtoCustomerIU);

    public void deleteCustomer(Integer id);
}
