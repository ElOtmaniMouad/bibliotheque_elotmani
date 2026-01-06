package com.aghatec.ms_client.services;

import com.aghatec.ms_client.entities.Client;
import com.aghatec.ms_client.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService implements ClientInterface {

    @Autowired
    ClientRepository clientRepository;

    @Override
    public List<Client> getClients(){
        return clientRepository.findAll();
    }

    @Override
    public Optional<Client> getClient(String id){
        return clientRepository.findById(id);
    }
    @Override
    public Client addClient(Client client){
        Client cl = Client.builder()
                .idClient(client.getIdClient())
                .name(client.getName())
                .email(client.getEmail())
                .build();
        clientRepository.save(cl);
        return cl;
    }

    @Override
    public void removeClient(String id){
        clientRepository.deleteById(id);
    }
}