package com.erenyaman.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoicesIU {
 @NotEmpty(message = "Name field cannot be left blank!")
  @Size(min = 5, max = 5 ,message = "The firstName field must be at least 5 characters and at most 5 characters.")
   private String series;

   @Size(min = 10, max =10,message ="The firstName field must be at least 10 characters and at most 10 characters." )
   private Long Invoice;

   @NotEmpty(message = "Name field cannot be left blank!")
   private int customer_id;

   private int discount;

   @NotEmpty(message = "Name field cannot be left blank!")
   private int total;



}
