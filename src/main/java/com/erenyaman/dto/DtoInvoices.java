package com.erenyaman.dto;

import com.erenyaman.entites.Customers;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoices {

    private String  series;

    private Long Invoice;

    private Double totalBeforediscount;

    private  Double totalAfterdiscount;

    private Double discount;


    private List<DtoInvoiceItems> invoiceItems=new ArrayList<>();




}
