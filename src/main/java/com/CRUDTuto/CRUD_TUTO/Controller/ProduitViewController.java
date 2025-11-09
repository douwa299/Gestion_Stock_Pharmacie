package com.CRUDTuto.CRUD_TUTO.Controller;

import com.CRUDTuto.CRUD_TUTO.Entity.Produit;
import com.CRUDTuto.CRUD_TUTO.Service.CategorieService;
import com.CRUDTuto.CRUD_TUTO.Service.FournisseurService;
import com.CRUDTuto.CRUD_TUTO.Service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produits/view")
public class ProduitViewController {

    @Autowired
    private ProduitService produitService;

    @Autowired
    private CategorieService categorieService;

    @Autowired
    private FournisseurService fournisseurService;

    // Liste tous les produits
    @GetMapping
    public String listProduits(Model model) {
        model.addAttribute("produits", produitService.getAllProduits());
        return "produit/list";
    }

    // Formulaire d'ajout
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieService.getAllCategories());
        model.addAttribute("fournisseurs", fournisseurService.getAllFournisseurs());
        return "produit/add";
    }

    // Soumission du formulaire d'ajout
    @PostMapping("/add")
    public String addProduit(@ModelAttribute Produit produit) {
        produitService.saveProduit(produit);
        return "redirect:/produits/view";
    }

    // Formulaire d'édition
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Produit produit = produitService.getProduitById(id);
        model.addAttribute("produit", produit);
        model.addAttribute("categories", categorieService.getAllCategories());
        model.addAttribute("fournisseurs", fournisseurService.getAllFournisseurs());
        return "produit/edit";
    }

    // Soumission du formulaire d'édition
    @PostMapping("/edit")
    public String editProduit(@ModelAttribute Produit produit) {
        produitService.saveProduit(produit);
        return "redirect:/produits/view";
    }

    // Supprimer un produit
    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
        return "redirect:/produits/view";
    }
}

