package com.erenyaman.Repository;

import com.erenyaman.Entites.Items;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ItemsRepository extends JpaRepository<Items, Integer> {

    Optional<Items> findByName(String name);


}
