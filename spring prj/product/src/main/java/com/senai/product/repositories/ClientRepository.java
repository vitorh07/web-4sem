package com.senai.product.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.senai.product.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long>{
    
}
