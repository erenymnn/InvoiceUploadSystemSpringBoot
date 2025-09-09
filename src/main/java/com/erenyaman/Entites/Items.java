package com.erenyaman.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Items {
//items olmuyordu id hatası veriyordu sqlsorgusuna -- En yüksek ID'yi kontrol et
//SELECT MAX(id) FROM items;
//
//-- Sequence'i güncelle
//SELECT setval('items_id_seq', (SELECT MAX(id) FROM items)); bunu yaz otomatik 4 e atayacak 3 tane varsa id
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private double price;

    //cascade = CascadeType.ALL → item silindiğinde bağlı invoiceitems otomatik silinir.
    // orphanRemoval = true → ilişkisi kopan invoiceitems’lar silinir.

    @OneToMany(mappedBy = "item", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceItems> invoiceItems = new ArrayList<>();




}
