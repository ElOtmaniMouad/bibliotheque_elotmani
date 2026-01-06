package com.aghatec.ms_client.services;

import com.aghatec.ms_client.entities.Client;
import java.util.List;
import java.util.Optional;

public interface ClientInterface {
    public List<Client> getClients();
    public Optional<Client> getClient(String id);
    public Client addClient(Client client);
    public void removeClient(String id);
}
