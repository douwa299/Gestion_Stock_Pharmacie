package com.CRUDTuto.CRUD_TUTO.Service;

import com.CRUDTuto.CRUD_TUTO.Entity.Fournisseur;
import com.CRUDTuto.CRUD_TUTO.Repository.FournisseurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FournisseurService {

    @Autowired
    private FournisseurRepository fournisseurRepository;

    // Get all fournisseurs
    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurRepository.findAll();
    }

    // Get fournisseur by ID
    public Fournisseur getFournisseurById(Long id) {
        return fournisseurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fournisseur not found with id: " + id));
    }

    // Save fournisseur (create or update)
    public Fournisseur saveFournisseur(Fournisseur fournisseur) {
        return fournisseurRepository.save(fournisseur);
    }

    // Update fournisseur
    public Fournisseur updateFournisseur(Long id, Fournisseur fournisseurDetails) {
        Fournisseur fournisseur = getFournisseurById(id);
        fournisseur.setNom(fournisseurDetails.getNom());
        fournisseur.setAdresse(fournisseurDetails.getAdresse());
        // Add other fields if needed
        return fournisseurRepository.save(fournisseur);
    }

    // Delete fournisseur
    public void deleteFournisseur(Long id) {
        Fournisseur fournisseur = getFournisseurById(id);
        fournisseurRepository.delete(fournisseur);
    }
}
