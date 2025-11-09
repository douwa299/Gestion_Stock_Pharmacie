package com.CRUDTuto.CRUD_TUTO.Service;

import com.CRUDTuto.CRUD_TUTO.Entity.Produit;
import com.CRUDTuto.CRUD_TUTO.Entity.Tag;
import com.CRUDTuto.CRUD_TUTO.Repository.ProduitRepository;
import com.CRUDTuto.CRUD_TUTO.Repository.CategorieRepository;
import com.CRUDTuto.CRUD_TUTO.Repository.FournisseurRepository;
import com.CRUDTuto.CRUD_TUTO.Repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private TagRepository tagRepository;

    // Get all produits
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    // Get produit by ID
    public Produit getProduitById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found with id: " + id));
    }

    // Save or update produit (handles nested JSON)
    public Produit saveProduit(Produit produit) {

        // Map Categorie
        if (produit.getCategorie() != null && produit.getCategorie().getId() != null) {
            produit.setCategorie(
                    categorieRepository.findById(produit.getCategorie().getId())
                            .orElseThrow(() -> new RuntimeException("Categorie not found"))
            );
        }

        // Map Fournisseur
        if (produit.getFournisseur() != null && produit.getFournisseur().getId() != null) {
            produit.setFournisseur(
                    fournisseurRepository.findById(produit.getFournisseur().getId())
                            .orElseThrow(() -> new RuntimeException("Fournisseur not found"))
            );
        }

        // Map Tags
        if (produit.getTags() != null && !produit.getTags().isEmpty()) {
            Set<Tag> tags = produit.getTags().stream()
                    .map(t -> tagRepository.findById(t.getId())
                            .orElseThrow(() -> new RuntimeException("Tag not found: " + t.getId())))
                    .collect(Collectors.toSet());
            produit.setTags(tags);
        }

        // DetailProduit will be saved automatically if using @OneToOne(cascade = CascadeType.ALL)

        return produitRepository.save(produit);
    }

    // Update produit explicitly
    public Produit updateProduit(Long id, Produit produitDetails) {
        Produit produit = getProduitById(id);
        produit.setNom(produitDetails.getNom());
        produit.setDescription(produitDetails.getDescription());
        produit.setPrix(produitDetails.getPrix());

        // Update relations if present
        if (produitDetails.getCategorie() != null) produit.setCategorie(produitDetails.getCategorie());
        if (produitDetails.getFournisseur() != null) produit.setFournisseur(produitDetails.getFournisseur());
        if (produitDetails.getDetail() != null) produit.setDetail(produitDetails.getDetail());
        if (produitDetails.getTags() != null) produit.setTags(produitDetails.getTags());

        return saveProduit(produit);
    }

    // Delete produit
    public void deleteProduit(Long id) {
        Produit produit = getProduitById(id);
        produitRepository.delete(produit);
    }
}

