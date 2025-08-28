package com.erenyaman.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;


public class DtoInvoiceItemsIU {
    @NotEmpty(message = "Name field cannot be left blank!")
    private Long id;

    @Size(min = 10, max =10,message ="The firstName field must be at least 10 characters and at most 10 characters." )
    @NotEmpty(message = "Name field cannot be left blank!")
    private int invoice_id;

    @NotEmpty(message = "Name field cannot be left blank!")
    private int item_id;

    private int quantity;

    @NotEmpty(message = "Name field cannot be left blank!")
    private double total;
}
