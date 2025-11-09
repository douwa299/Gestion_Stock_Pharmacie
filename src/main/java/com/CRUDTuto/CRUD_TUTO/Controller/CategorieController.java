package com.CRUDTuto.CRUD_TUTO.Controller;

import com.CRUDTuto.CRUD_TUTO.Entity.Categorie;
import com.CRUDTuto.CRUD_TUTO.Service.CategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories") // separate API path
public class CategorieController {

    @Autowired
    private CategorieService categorieService;

    // Get all categories
    @GetMapping
    public List<Categorie> getAllCategories() {
        return categorieService.getAllCategories();
    }

    // Get category by ID
    @GetMapping("/{id}")
    public Categorie getCategorieById(@PathVariable Long id) {
        return categorieService.getCategorieById(id);
    }

    // Create category
    @PostMapping
    public Categorie addCategorie(@RequestBody Categorie categorie) {
        return categorieService.saveCategorie(categorie);
    }

    // Update category
    @PutMapping("/{id}")
    public Categorie updateCategorie(@PathVariable Long id, @RequestBody Categorie categorie) {
        return categorieService.updateCategorie(id, categorie);
    }

    // Delete category
    @DeleteMapping("/{id}")
    public String deleteCategorie(@PathVariable Long id) {
        categorieService.deleteCategorie(id);
        return "Categorie with id " + id + " deleted successfully!";
    }
}
