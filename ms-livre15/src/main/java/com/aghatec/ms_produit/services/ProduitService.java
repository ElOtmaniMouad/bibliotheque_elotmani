package com.aghatec.ms_produit.services;

import com.aghatec.ms_produit.entities.Produit;
import com.aghatec.ms_produit.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService implements ProduitInterface {

    @Autowired
    ProduitRepository produitRepository;

    @Override
    public List<Produit> getProduits(){
        return produitRepository.findAll();
    }

    @Override
    public Optional<Produit> getProduit(String id){
        return produitRepository.findById(id);
    }
    @Override
    public Produit addProduit(Produit produit){
        Produit prod = Produit.builder()
                .id(produit.getId())
                .name(produit.getName())
                .description(produit.getDescription())
                .price(produit.getPrice())
                .imageUrl(produit.getImageUrl())
                .build();
        produitRepository.save(prod);
        return prod;
    }

    @Override
    public void removeProduit(String id){
        produitRepository.deleteById(id);
    }
}