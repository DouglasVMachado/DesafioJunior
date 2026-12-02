package dev.desafio.desafioJunior.service;

import dev.desafio.desafioJunior.entity.Client;
import dev.desafio.desafioJunior.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client create(Client client){
        return clientRepository.save(client);
    }

    public List<Client> findAll(){
        return clientRepository.findAll();
    }

    public Optional<Client> findById(Long id){
        return clientRepository.findById(id);
    }

    public void delete(Long id){
        clientRepository.deleteById(id);
    }

    public Client update(Long id, Client client){
        if(clientRepository.existsById(id)){
            client.setId(id);
            return clientRepository.save(client);
        }
        return null;
    }

    public void validationClient(Client client){
        List<Client> clients = clientRepository.findAll();
        for (Client client1 : clients){
            if(client1.getEmail() == client.getEmail()){
                throw new IllegalArgumentException("Erro: email ja existe tente com outro");
            }
        }

    }

}
