package com.erenyaman.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoCustomer {

    private Integer id;

    private String tckn;

    private String first_name;

    private String last_name;

    //dto oldugu icin sadece veriyi tasımak icin kullanıyoruz
    private List<DtoInvoices> invoices= new ArrayList<>(); // arraylist yapma sebebimiz null gelmesin her zaman liste olsun.
}
