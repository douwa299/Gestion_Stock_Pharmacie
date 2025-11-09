package com.CRUDTuto.CRUD_TUTO.Repository;

import com.CRUDTuto.CRUD_TUTO.Entity.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {
    // Optionally add custom queries
}
