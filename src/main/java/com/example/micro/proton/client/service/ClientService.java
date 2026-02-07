package com.example.micro.proton.client.service;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.micro.proton.client.ProtonClientServiceApplication;
import com.example.micro.proton.client.config.Messages;
import com.example.micro.proton.client.exception.SimplesConstant;
import com.example.micro.proton.client.model.Client;
import com.example.micro.proton.client.repository.ClientRepository;
import com.example.micro.proton.client.response.ClientResponse;

@Service
public class ClientService {

	@Autowired
	ClientRepository clientRepository;
	@Autowired
	Messages messages;
	
	Logger logger = LoggerFactory.getLogger(ProtonClientServiceApplication.class);
	
	public ResponseEntity<Object> createclient(@Valid Client client) {
		
		if (clientRepository.existsByEmail(client.getEmail())) {
			return ResponseEntity.ok(new ClientResponse(SimplesConstant.EXIST.getCode(),messages.get("client.mail")));
		}
		client.setCreatedDate(new Date());
		clientRepository.save(client);
		return ResponseEntity.ok(new ClientResponse(SimplesConstant.OK.getCode(),messages.get("client.create"),client));		
}	
	
	public ResponseEntity<?> deleteClient(@RequestParam(name = "id") String id) {
		clientRepository.deleteById(id);
		return ResponseEntity.ok(new ClientResponse(messages.get("client.delete")));
	}

    public ResponseEntity<List<Client>> findAllOrderByOrgNameAsc() {
    	List<Client> client = clientRepository.findAll(Sort.by(Sort.Direction.ASC, "orgName"));
    	return ResponseEntity.ok(client); 
    }
    
   
    public ResponseEntity<List<Client>> findAllOrderByPersonNameDESC() {
    	List<Client> client = clientRepository.findAll(Sort.by(Sort.Direction.DESC, "personName"));
    	return ResponseEntity.ok(client);
    }
    
//    public ResponseEntity<?> Mobnum(@RequestParam (name="phone") String phone){
//    	Pattern p3 = Pattern.compile(phone);
//    	Matcher m3 = p3.matcher(phone);
//    		if(m3.matches() != true)
//    		{
//	  return ResponseEntity.ok(new ClientResponse(messages.get("client.ph.fail")));
//    		}
//    		else 
//	  return ResponseEntity.ok(m3);
//    }
    
	public ResponseEntity<Object> getClient(@PathVariable String id) {
	 	Optional<Client> client = clientRepository.findById(id);
	 	if (client != null) {
	 		logger.info("userfound:{}",client);
	 		return ResponseEntity.ok(client);
	 	} else {
	 		try {
	 			throw new Exception();
	 		}catch(Exception e) {
	 			e.printStackTrace();
	 			logger.error("User not found with ID: {}",id);
	 		}
	 		return ResponseEntity.ok(new ClientResponse(messages.get("client.details")));
	 	}
	 }
		
	public ResponseEntity<Object> updateClient(@Valid @RequestBody Client client) {
		Map<String, Client> response = new HashMap<>();
		Client clientlist = clientRepository.findById(client.getId()).get();
		clientlist.setOrgName(client.getOrgName() != null ? client.getOrgName() : clientlist.getOrgName());
		clientlist.setPersonName(client.getPersonName() != null ? client.getPersonName() : clientlist.getPersonName());
		clientlist.setEmail(client.getEmail() != null ? client.getEmail() : clientlist.getEmail());
		clientlist.setIndustry(client.getIndustry() != null ? client.getIndustry() : clientlist.getIndustry());
		clientlist.setPhone(client.getPhone() != null ? client.getPhone() : clientlist.getPhone());
		clientlist.setSite(client.getSite() != null ? client.getSite() : clientlist.getSite());
		clientlist.setAddress(client.getAddress() != null ? client.getAddress() : clientlist.getAddress());
		clientlist.setNotes(client.getNotes() != null ? client.getNotes() : clientlist.getNotes());
		clientlist.setLastModifiedDate(clientlist.getLastModifiedDate());
		clientlist.setCreatedDate(clientlist.getCreatedDate());
		client.setLastModifiedDate(new Date());
		clientRepository.save(clientlist);
		return ResponseEntity.ok(new ClientResponse(SimplesConstant.OK.getCode(),messages.get("client.update"),client));
}

}
