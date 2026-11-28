package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;

import java.util.List;

public interface IclientService {
    List<ClientDTO> retrieveAllClients();
    ClientDTO addClient(ClientDTO client);
    ClientDTO updateClient(ClientDTO client);
    ClientDTO retrieveClient(Long idClient);
    Client retrieveById(Long id);
    void removeClient(Long idClient);
    List<Client> addClients(List<Client> clients);
}
