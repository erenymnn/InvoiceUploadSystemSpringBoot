package com.erenyaman.Repository;

import com.erenyaman.entites.Invoices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoicesRepository extends JpaRepository<Invoices,Integer> {

    @Query(value = "from Invoices ", nativeQuery = false)
     List<Invoices> findAllInvoices();
}
