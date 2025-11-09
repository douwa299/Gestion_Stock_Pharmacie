package com.CRUDTuto.CRUD_TUTO.Controller;

import com.CRUDTuto.CRUD_TUTO.Entity.Produit;
import com.CRUDTuto.CRUD_TUTO.Service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits") // Separate API path
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    // Get all products
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    // Get product by id
    @GetMapping("/{id}")
    public Produit getProduit(@PathVariable Long id) {
        return produitService.getProduitById(id);
    }

    // Create product
    @PostMapping
    public Produit addProduit(@RequestBody Produit produit) {
        return produitService.saveProduit(produit);
    }

    // Update product
    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        // Keep service logic same as view controller: saveProduit handles both create & update
        produit.setId(id); // ensure the ID is set for update
        return produitService.saveProduit(produit);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
        return "Produit with id " + id + " deleted successfully!";
    }
}
