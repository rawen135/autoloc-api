package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.web.mapper.ClientMapper;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class ClientService implements IclientService{
    private final ClientRepository clRepo;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientDTO> retrieveAllClients() {
        List<Client> clients = StreamSupport.stream(clRepo.findAll().spliterator(), false).toList();
        return clientMapper.toDTOs(clients);
    }

    @Override
    public ClientDTO addClient(ClientDTO client) {
        Client savedClient = clRepo.save(clientMapper.toEntity(client));
        return clientMapper.toDTO(savedClient);
    }

    @Override
    public ClientDTO updateClient(ClientDTO client) {
        Client savedClient = clRepo.save(clientMapper.toEntity(client));
        return clientMapper.toDTO(savedClient);
    }

    @Override
    public ClientDTO retrieveClient(Long idClient) {
        return clRepo.findById(idClient)
                .map(clientMapper::toDTO)
                .orElse(null);
    }

    @Override
    public Client retrieveById(Long id) {
        return clRepo.findById(id).orElse(null);
    }

    @Override
    public void removeClient(Long idClient) {
        clRepo.deleteById(idClient);

    }

    @Override
    public List<Client> addClients(List<Client> clients) {
        return (List<Client>) clRepo.saveAll(clients);
    }
}
