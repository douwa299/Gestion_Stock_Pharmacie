package com.CRUDTuto.CRUD_TUTO.Controller;

import com.CRUDTuto.CRUD_TUTO.Entity.DetailProduit;
import com.CRUDTuto.CRUD_TUTO.Service.DetailProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/detailproduits")
public class DetailProduitController {

    @Autowired
    private DetailProduitService detailProduitService;

    @GetMapping
    public List<DetailProduit> getAllDetailProduits() {
        return detailProduitService.getAllDetailProduits();
    }

    @GetMapping("/{id}")
    public DetailProduit getDetailProduitById(@PathVariable Long id) {
        return detailProduitService.getDetailProduitById(id);
    }

    @PostMapping
    public DetailProduit addDetailProduit(@RequestBody DetailProduit detailProduit) {
        return detailProduitService.saveDetailProduit(detailProduit);
    }

    @PutMapping("/{id}")
    public DetailProduit updateDetailProduit(@PathVariable Long id, @RequestBody DetailProduit detailProduit) {
        detailProduit.setId(id);
        return detailProduitService.saveDetailProduit(detailProduit);
    }

    @DeleteMapping("/{id}")
    public void deleteDetailProduit(@PathVariable Long id) {
        detailProduitService.deleteDetailProduit(id);
    }
}
