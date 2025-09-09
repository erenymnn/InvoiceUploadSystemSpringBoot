package com.erenyaman.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity // bu sınıfın veritabanı tablosuna karşılık geldigini soyluyor
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name")
    private String first_name;

    @Column(name = "last_name")
    private String last_name;

    @Column(name = "tckn")
    private String tckn;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true) // bu ile ilişkili yerler silinir örnegin customer id 1 sildiginde ona baglı invoice ve invoiceitemslar silinir.
    private List<Invoices> invoices; // müşteriye baglı tüm faturaları tutan liste

}
