package com.erenyaman.Entites;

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
    private Integer id;



    @Column(name="productQuantity")
    private Integer productQuantity;

    @Column(name="productTotal")
    private Double productTotalPrice;

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    private Invoices invoice;

    @ManyToOne
    private Items item;


}
