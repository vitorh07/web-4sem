package com.senai.product.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.senai.product.entities.Client;
import com.senai.product.repositories.ClientRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClientService {

    private  ClientRepository repository;

    public List<Client> getAllClients(){
        return repository.findAll();
    }
    
    
    public Client findById(Long id) {
        return repository.findById(id)
                         .orElseThrow(() -> new EntityNotFoundException());
    }
}
