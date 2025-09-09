package com.erenyaman.Controller;

import com.erenyaman.Dto.DtoCustomer;
import com.erenyaman.Dto.DtoCustomerIU;

import java.util.List;

public interface ICustomerController {

    List<DtoCustomer> getAllCustomers();

    DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU); // dto yapma sebebimiz sadece ihtiyacımız olan alanlar

    // TCKN ile çağırma
    DtoCustomer getCustomerByTckn(String tckn);

    DtoCustomer updateCustomerByTckn(String tckn, DtoCustomerIU dtoCustomerIU);

    // TCKN ile silme
    void deleteCustomerByTckn(String tckn);
}
