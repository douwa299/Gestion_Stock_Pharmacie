package com.CRUDTuto.CRUD_TUTO.Repository;

import com.CRUDTuto.CRUD_TUTO.Entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    // Optionally add custom queries
}
