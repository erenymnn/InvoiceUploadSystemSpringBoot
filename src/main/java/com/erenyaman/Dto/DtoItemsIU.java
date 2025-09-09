package com.erenyaman.Dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoItemsIU {



    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private double price;
}
