package com.aghatec.ms_commande.services;


import com.aghatec.ms_commande.entities.Commande;

import java.util.List;
import java.util.Optional;

public interface CommandeInterface {
    public List<Commande> getCommands();
    public Commande getCommand(Long id);
    public Commande addCommand(Commande client);
    public void removeCommand(Long id);
    public List<Commande> getUserCommandes(String id);
}
