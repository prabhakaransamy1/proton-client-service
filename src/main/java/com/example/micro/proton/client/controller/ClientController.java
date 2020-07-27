package com.example.micro.proton.client.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.micro.proton.client.base.BaseLoggerController;
import com.example.micro.proton.client.model.Client;
import com.example.micro.proton.client.repository.ClientRepository;
import com.example.micro.proton.client.request.ClientRequest;
import com.example.micro.proton.client.response.MessageResponse;
import com.example.micro.proton.client.response.Response;



@RestController
@RequestMapping("/")
public class ClientController extends BaseLoggerController{
	@Autowired
	ClientRepository clientRepository;
	@Autowired
	MongoTemplate mongoTemplate;
	
	
	@PostMapping("/clientadd") 
	public ResponseEntity<Object> addclient(@Valid @RequestBody  ClientRequest clientRequest) throws IOException {
		if (clientRepository.existsByEmail(clientRequest.getEmail())) {
			return ResponseEntity
					.badRequest()
					.body(new MessageResponse("Error: Email is already taken!","FAILURE"));		
		}
		
		Client client = new Client(clientRequest.getOrgName(),
									clientRequest.getPersonName(),
									clientRequest.getEmail(),
									clientRequest.getIndustry(),
									clientRequest.getPhone(),
									clientRequest.getSite(),
									clientRequest.getAddress(),
									clientRequest.getNotes(),
									clientRequest.getStatus());
//		UserDetails loggedInUser = (UserDetails)SecurityContextHolder.getContext().getAuthentication().getPrincipal();	
//		User useradd = userRepository.findByUsernameAndPassword(loggedInUser.getUsername(), loggedInUser.getPassword());
		String status = "active";
		if(client.getStatus().equals(status)){
			
		String time = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(Calendar.getInstance().getTime());
		client.setCreatedDate(time);
//		client.setCreated_by(useradd.getId());
		clientRepository.save(client);
		return ResponseEntity.ok(client);
		}
		return ResponseEntity.ok("Permission restricted");
		
		}
	@RequestMapping(path = "/deleteclient", method = RequestMethod.DELETE)
	public String deleteClient1(@RequestParam(name = "id") String id) {
		clientRepository.deleteById(id);
		return "Client deleted succesfully";
	}
	
	@GetMapping("/clientlist")
	@ResponseBody
	public Map<String, List<Client>> details(HttpServletResponse list1) {
		Map <String,List <Client>> list=new HashMap<>();
		List <Client> clientPage = new ArrayList<>();
		clientPage = clientRepository.findAll();
		list.put("data",clientPage);
		return list;
	}
	@GetMapping("/{client}")
	public ResponseEntity<Object> getClientByFilter(@Valid @PathVariable("client") String orgName,@Valid @PathVariable("client") String personName,@Valid @PathVariable("client") String email,@Valid @PathVariable("client") String industry){
					 List<Client> client = clientRepository.findByOrgNameIgnoreCaseContainingOrPersonNameIgnoreCaseContainingOrEmailIgnoreCaseContainingOrIndustryIgnoreCaseContaining(orgName, personName, email,industry);
					 if(client.isEmpty()) {
						 return ResponseEntity
								 .badRequest()
								 .body(new MessageResponse("Error:Search again!","FAILURE"));	
							
						}
					 return ResponseEntity.ok(client);
				 }
	@GetMapping("/pageable")
	public ResponseEntity<Object> getPageBySort(Pageable pageable){
					 Page<Client> client = clientRepository.findAll(pageable);
					 if(client.isEmpty()) {
						 return ResponseEntity
								 .badRequest()
								 .body(new MessageResponse("Error:Search again!","FAILURE"));	
							
						}
					 return ResponseEntity.ok(client);
				 }
	
	
	@GetMapping("/clientdetail/{id}")
	@ResponseBody
	 public Object getClient(@PathVariable String id) {
	 	Optional<Client> client = clientRepository.findById(id);
	 	if (client != null) {
	 		return client.get();
	 	} else {
	 		return "Client not found";
	 	}
	 }
	
	@RequestMapping(value = "/updateclient", method = { RequestMethod.POST, RequestMethod.GET })
	@ResponseBody
	public Response editUser(@Valid @RequestBody Client client) {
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
//		clientlist.setCreated_by(clientlist.getCreated_by());

//		UserDetails userpass = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		User userdata = userRepository.findByUsernameAndPassword(userpass.getUsername(), userpass.getPassword());
		String datatimes = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(Calendar.getInstance().getTime());
//		userlist.setLast_modified_by(userdata.getId());
		clientlist.setLastModifiedDate(datatimes);
		clientRepository.save(clientlist);
		if(client.getStatus().equals("active")) {
			return response("Client updated successfully ", clientlist);
		}
		return response("Your status is inactive");
	}
}
