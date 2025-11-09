package com.CRUDTuto.CRUD_TUTO.Controller;

import com.CRUDTuto.CRUD_TUTO.Entity.Fournisseur;
import com.CRUDTuto.CRUD_TUTO.Service.FournisseurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fournisseurs") // API path
public class FournisseurController {

    @Autowired
    private FournisseurService fournisseurService;

    // Get all fournisseurs
    @GetMapping
    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurService.getAllFournisseurs();
    }

    // Get fournisseur by ID
    @GetMapping("/{id}")
    public Fournisseur getFournisseurById(@PathVariable Long id) {
        return fournisseurService.getFournisseurById(id);
    }

    // Create fournisseur
    @PostMapping
    public Fournisseur addFournisseur(@RequestBody Fournisseur fournisseur) {
        return fournisseurService.saveFournisseur(fournisseur);
    }

    // Update fournisseur
    @PutMapping("/{id}")
    public Fournisseur updateFournisseur(@PathVariable Long id, @RequestBody Fournisseur fournisseur) {
        return fournisseurService.updateFournisseur(id, fournisseur);
    }

    // Delete fournisseur
    @DeleteMapping("/{id}")
    public String deleteFournisseur(@PathVariable Long id) {
        fournisseurService.deleteFournisseur(id);
        return "Fournisseur with id " + id + " deleted successfully!";
    }
}
