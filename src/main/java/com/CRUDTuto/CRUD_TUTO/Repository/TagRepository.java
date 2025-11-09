package com.CRUDTuto.CRUD_TUTO.Repository;

import com.CRUDTuto.CRUD_TUTO.Entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long> {
    // Optionally add custom queries
}
