package com.erenyaman.Service;

import com.erenyaman.Dto.DtoCustomer;
import com.erenyaman.Dto.DtoCustomerIU;

import java.util.List;

public interface ICustomerService {

    List<DtoCustomer> getAllCustomers();

    DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);//Kullanıcıdan veya API’den gelen veri buradan gelir.

    // TCKN ile çağırma
    DtoCustomer getCustomerByTckn(String tckn);

    // TCKN ile güncelleme
    DtoCustomer updateCustomerByTckn(String tckn, DtoCustomerIU dtoCustomerIU);

    // TCKN ile silme
    void deleteCustomerByTckn(String tckn);

/*
    IU (Input) → API’den gelen veri.

    DTO → API’ye döndürülecek veri, entity gizliliği sağlar.

 */
}
