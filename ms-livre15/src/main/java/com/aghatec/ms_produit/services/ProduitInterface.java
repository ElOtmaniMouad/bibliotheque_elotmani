package com.aghatec.ms_produit.services;


import com.aghatec.ms_produit.entities.Produit;

import java.util.List;
import java.util.Optional;

public interface ProduitInterface {
    public List<Produit> getProduits();
    public Optional<Produit> getProduit(String id);
    public Produit addProduit(Produit client);
    public void removeProduit(String id);
}
