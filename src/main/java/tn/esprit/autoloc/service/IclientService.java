package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;

import java.util.List;

public interface IclientService {
    List<Client> retrieveAllClients();
    Client addClient(Client c);
    Client updateClient(Client c);
    Client retrieveClient(Long idClient);
    Client retrieveById(Long id);
    void removeClient(Long idClient);
    List<Client> addClients(List<Client> clients);
}
