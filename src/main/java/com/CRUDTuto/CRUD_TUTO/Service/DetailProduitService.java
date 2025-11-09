package com.CRUDTuto.CRUD_TUTO.Service;

import com.CRUDTuto.CRUD_TUTO.Entity.DetailProduit;
import com.CRUDTuto.CRUD_TUTO.Repository.DetailProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DetailProduitService {

    @Autowired
    private DetailProduitRepository detailProduitRepository;

    public List<DetailProduit> getAllDetailProduits() {
        return detailProduitRepository.findAll();
    }

    public DetailProduit getDetailProduitById(Long id) {
        return detailProduitRepository.findById(id).orElse(null);
    }

    public DetailProduit saveDetailProduit(DetailProduit detailProduit) {
        return detailProduitRepository.save(detailProduit);
    }

    public void deleteDetailProduit(Long id) {
        detailProduitRepository.deleteById(id);
    }
}
