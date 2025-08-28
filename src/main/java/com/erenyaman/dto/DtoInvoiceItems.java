package com.erenyaman.dto;


import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoiceItems {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

   @Column(name = "invoice_id")
    private Long invoice_id;

   @Column(name="item_id")
    private Long item_id;

   @Column(name = "quantity")
    private Long quantity;

   @Column(name="total")
    private double total;


}
