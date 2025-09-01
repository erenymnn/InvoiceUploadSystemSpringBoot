package com.erenyaman.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoCustomer {//onetomany invoice bağlıcam

    private Integer id;

    private String tckn;

    private String first_name;

    private String last_name;

    private List<DtoInvoices> invoices= new ArrayList<>();
}
