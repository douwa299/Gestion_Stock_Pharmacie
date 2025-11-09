package com.CRUDTuto.CRUD_TUTO.Repository;

import com.CRUDTuto.CRUD_TUTO.Entity.DetailProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {
    // Optionally add custom queries
}
