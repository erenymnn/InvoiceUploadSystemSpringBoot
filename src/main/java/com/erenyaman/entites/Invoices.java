package com.erenyaman.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "invoices")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invoices {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="series")
    private String series;

    @Column(name="Invoice")
    private Long Invoice;

    @Column(name="discount")
    private int discount;

    @Column(name="total")
    private int total;

    @OneToMany
    private List<InvoiceItems>  invoiceItems;

}
