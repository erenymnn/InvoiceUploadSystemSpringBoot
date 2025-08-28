package com.erenyaman.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "invoiceitems")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItems {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="quantity")
    private int quantity;

    @Column(name="total")
    private double total;

    @OneToOne
    private Items item;


}
