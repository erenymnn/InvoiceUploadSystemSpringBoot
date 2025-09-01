package com.erenyaman.dto;


import com.erenyaman.entites.Items;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoInvoiceItems {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer id;


    @Column(name = "productQuantity")
    private Integer productQuantity;

    @Column(name ="productTotalPrice")
    private Double productTotalPrice;

    private DtoItems item;


}
