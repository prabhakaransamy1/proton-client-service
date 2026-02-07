package com.example.micro.proton.client.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.micro.proton.client.model.Client;
@Repository
public interface ClientRepository extends MongoRepository<Client, String> {


	List<Client> findByOrgNameIgnoreCaseContainingOrPersonNameIgnoreCaseContainingOrEmailIgnoreCaseContainingOrIndustryIgnoreCaseContaining(
			 String orgName,  String personName,  String email, String industry);

	boolean existsByEmail(String email);
	
	@Query("FROM Client ORDER BY orgName ASC")
    List<Client> findAllOrderByOrgNameAsc();

    @Query("FROM Client")
	List<Client> findAllOrderByOrgNameAsc(List<Client> client);

}


/*
 * @Query("FROM City ORDER BY population ASC") List<City>
 * findAllOrderByPopulationAsc();
 * 
 * @Query("FROM City") List<City> findAllOrderByNameAsc(Sort sort);
 */













