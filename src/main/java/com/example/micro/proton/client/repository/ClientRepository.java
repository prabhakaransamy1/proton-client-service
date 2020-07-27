package com.example.micro.proton.client.repository;

import java.util.List;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.micro.proton.client.model.Client;
@Repository
public interface ClientRepository extends MongoRepository<Client, String> {

	boolean existsByEmail(String email);

	List<Client> findByOrgNameIgnoreCaseContainingOrPersonNameIgnoreCaseContainingOrEmailIgnoreCaseContainingOrIndustryIgnoreCaseContaining(
			@Valid String orgName, @Valid String personName, @Valid String email, @Valid String industry);

	List<Client> findByOrderByOrgNameAsc();
}
