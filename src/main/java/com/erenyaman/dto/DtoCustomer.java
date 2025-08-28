package com.erenyaman.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoCustomer { //onetomany invoice bağlıcam

    private Long tckn;

    private String first_name;

    private String last_name;

    private List<DtoInvoices> dto_invoices= new ArrayList<>();
}
