package com.erenyaman.Entites;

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
    private Integer id;

    @Column(name = "series")
    private String series;

    @Column(name = "Invoice")
    private Long Invoice;

    @Column(name = "discount")
    private Double discount;


    @Column(name = "totalBeforediscount")
    private Double totalBeforediscount;

    @Column(name = "totalAfterdiscount")
    private Double totalAfterdiscount;

   /* @Column(name = "total")
    private Double total;

Customers tarafı sadece ilişkiyi okumak için (mappedBy)

Invoices tarafı veritabanına yazma ve foreign key oluşturma için gerekli.
    */
   @ManyToOne   // bunu birbirine bağlamak için tabloyu olusturmak icin kullanıyoruz cunku ayrı bir yer degilde invoices içinde customer_id diye yer acıyor ordan baglanıyoruz
   @JoinColumn(name = "customer_id")
   private Customers customer;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceItems> invoiceItems;





}
