package com.example.micro.proton.client.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.micro.proton.client.model.Client;
@Repository
public interface ClientRepository extends MongoRepository<Client, String> {

	boolean existsByEmail(String email);

}
