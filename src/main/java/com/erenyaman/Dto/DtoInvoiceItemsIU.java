package com.erenyaman.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoiceItemsIU {



    @NotNull(message = "productQuantity cannot be left blank!")
    private Integer productQuantity;

    @NotNull(message = "productQuantity cannot be left blank!")
    private Integer itemId;

    @NotNull(message = "Invoice Series cannot be null!")
    private String invoiceNumber;



}
