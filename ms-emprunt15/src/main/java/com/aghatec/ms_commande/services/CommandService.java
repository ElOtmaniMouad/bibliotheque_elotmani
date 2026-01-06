package com.aghatec.ms_commande.services;

import com.aghatec.ms_commande.ClientOpenFeign;
import com.aghatec.ms_commande.ProduitOpenFeign;
import com.aghatec.ms_commande.entities.ClientDTO;
import com.aghatec.ms_commande.entities.Commande;
import com.aghatec.ms_commande.entities.ProduitDTO;
import com.aghatec.ms_commande.repository.CommandeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommandService implements CommandeInterface {

    @Autowired
    CommandeRepository commandeRepository;
    private final ClientOpenFeign clientOpenFeign;
    private final ProduitOpenFeign produitOpenFeign;
    @Override
    public List<Commande> getCommands(){
        List<Commande> commandes = commandeRepository.findAll();
        commandes.forEach( commande -> {
            if(commande.getIdProduit() != null){
                ProduitDTO produit = produitOpenFeign.findById(commande.getIdProduit());
                commande.setProduit(produit);
            }

            if(commande.getIdClient() !=  null){
                ClientDTO client = clientOpenFeign.findById(commande.getIdClient());
                commande.setClient(client);
            }
        } );
        return commandes;
    }

    @Override
    public Commande getCommand(Long id){
        Commande commande = commandeRepository.findById(id).orElse(null);
        if(commande.getIdClient() != null){
            ClientDTO client = clientOpenFeign.findById(commande.getIdClient());
            commande.setClient(client);
        }
        if(commande.getIdProduit() != null){
            ProduitDTO produit = produitOpenFeign.findById(commande.getIdProduit());
            commande.setProduit(produit);
        }
        return commande;
    }

    @Override
    public Commande addCommand(Commande commande){
        Commande prod = Commande.builder()
                .idProduit(commande.getIdProduit())
                .quantity(commande.getQuantity())
                .idClient(commande.getIdClient())
                .build();
        commandeRepository.save(prod);
        return prod;
    }

    @Override
    public void removeCommand(Long id){
        commandeRepository.deleteById(id);
    }

    @Override
    public List<Commande> getUserCommandes(String id){
        return commandeRepository.findByIdClient(id);
    }
}