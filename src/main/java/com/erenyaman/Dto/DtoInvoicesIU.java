package com.erenyaman.Dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoicesIU {

    @NotNull(message = "Series field cannot be null!")     // null olamaz ama "" olabilir demek bu
    @Size(min = 5, max = 5, message = "Series must be exactly 5 characters.")
    private String series;


    @NotNull(message = "Invoice field cannot be null!")
    @Min(value = 1000000000L, message = "Invoice must be exactly 10 digits.")
    @Max(value = 9999999999L, message = "Invoice must be exactly 10 digits.")
    private Long invoice;


    private Double discount;
  // @NotEmpty / null veya "" olamaz boş olamaz asla
    @NotNull(message = "Total cannot be null!")
    @Min(value = 0, message = "Total must be greater than or equal to 0.")
    private Double totalBeforediscount;

    @NotNull(message = "Customer TCKN cannot be null!")
    private String customerTckn;

}
