package com.erenyaman.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoices {

    private String series;

    private Long Invoice;

    private int total;




}
