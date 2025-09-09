package com.erenyaman.Repository;

import com.erenyaman.Entites.Invoices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoicesRepository extends JpaRepository<Invoices,Integer> {

   //findBySeries → Direkt Invoices tablosunda series alanı var → JPA otomatik yapıyor.

   //findByCustomerTckn → Invoices tablosunda customer.tckn diye direkt bir kolon yok → Biz JOIN ile tarif etmek zorundayız → @Query gerekiyor.

    @Query("SELECT i FROM Invoices i JOIN i.customer c WHERE c.tckn = :tckn")
    List<Invoices> findByCustomerTckn(@Param("tckn") String tckn);

    Optional<Invoices> findBySeries(String series);

}
