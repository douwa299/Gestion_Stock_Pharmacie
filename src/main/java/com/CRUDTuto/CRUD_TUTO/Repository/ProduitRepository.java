package com.CRUDTuto.CRUD_TUTO.Repository;

import com.CRUDTuto.CRUD_TUTO.Entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByNomContaining(String nom); // Example search method
}
