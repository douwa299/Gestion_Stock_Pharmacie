package com.CRUDTuto.CRUD_TUTO.Service;

import com.CRUDTuto.CRUD_TUTO.Entity.Categorie;
import com.CRUDTuto.CRUD_TUTO.Repository.CategorieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    // Get all categories
    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }

    // Get category by ID
    public Categorie getCategorieById(Long id) {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categorie not found with id: " + id));
    }

    // Save category (create or update)
    public Categorie saveCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    // Update category
    public Categorie updateCategorie(Long id, Categorie categorieDetails) {
        Categorie categorie = getCategorieById(id);
        categorie.setNom(categorieDetails.getNom());
        return categorieRepository.save(categorie);
    }

    // Delete category
    public void deleteCategorie(Long id) {
        Categorie categorie = getCategorieById(id);
        categorieRepository.delete(categorie);
    }
}
