package com.example.rxchange_rate.services;

import com.example.rxchange_rate.model.Client;
import com.example.rxchange_rate.repo.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
@Service
public class ClientService {
    private final ClientRepository clientRepository;
    BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public void  save(String login, String password){
        String pass = bcrypt.encode(password);
        Client client = new Client(login,pass);
        clientRepository.save(client);
    }
}
