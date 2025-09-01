package com.erenyaman.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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




}
