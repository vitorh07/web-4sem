package com.senai.product.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.product.entities.Client;
import com.senai.product.services.ClientService;

@RestController
@RequestMapping("/client")
public class ClientController {
    
    private ClientService service;

    @GetMapping
    public ResponseEntity<List<Client>> getAll() {
        return ResponseEntity.ok(service.getAllClients());
    }

    @GetMapping("{id}")
    public ResponseEntity<Client> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }
}
