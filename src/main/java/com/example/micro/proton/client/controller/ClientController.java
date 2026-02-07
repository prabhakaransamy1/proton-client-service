package com.example.micro.proton.client.controller;
import java.util.List;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.micro.proton.client.base.BaseLoggerController;
import com.example.micro.proton.client.config.Messages;
import com.example.micro.proton.client.exception.SimplesConstant;
import com.example.micro.proton.client.model.Client;
import com.example.micro.proton.client.repository.ClientRepository;
import com.example.micro.proton.client.response.MessageResponse;
import com.example.micro.proton.client.service.ClientService;



@RestController
@RequestMapping("/")
public class ClientController extends BaseLoggerController{
	@Autowired
	ClientRepository clientRepository;
	@Autowired
	ClientService clientService;
	@Autowired
	Messages messages;
	
	

	
	@PostMapping("/createclient")
	public ResponseEntity<Object> createclient(@Valid @RequestBody Client client) {
		
		return clientService.createclient(client);
	}
	
	@RequestMapping(path = "/deleteclient", method = RequestMethod.DELETE)
	public ResponseEntity<?> deleteclient(@RequestParam(name = "id") String id) {
		return clientService.deleteClient(id);	
	}
	@GetMapping("/{client}")
	public ResponseEntity<Object> getClientList( @PathVariable("client") String orgName, @PathVariable("client") String personName, @PathVariable("client") String email, @PathVariable("client") String industry){
		List<Client> client = clientRepository.findByOrgNameIgnoreCaseContainingOrPersonNameIgnoreCaseContainingOrEmailIgnoreCaseContainingOrIndustryIgnoreCaseContaining(orgName, personName, email, industry);
		if(client.isEmpty()) {
			 return ResponseEntity.badRequest()
						.body(new MessageResponse(SimplesConstant.ERROR.getCode(), messages.get("client.list.failure")));
				
			}
		 return ResponseEntity.ok(client);
	}
	@GetMapping("/clientlistasc")
    public ResponseEntity<Object> getClientByOrgName() {
		ResponseEntity<List<Client>> client = clientService.findAllOrderByOrgNameAsc();
		return ResponseEntity.ok(client);
	}
	@GetMapping("/clientlistdesc")						
    public ResponseEntity<Object> getClientByPersonName() {
		ResponseEntity<List<Client>> client = clientService.findAllOrderByPersonNameDESC();
		return ResponseEntity.ok(client);
	}
	
	@GetMapping("/clientdetail/{id}")
	@ResponseBody
	public ResponseEntity<Object> getclient(@PathVariable String id) {
		return clientService.getClient(id);	
	}
	
	
	@PutMapping("/updateclient")
	@ResponseBody
	public ResponseEntity<Object> updateclient(@Valid @RequestBody Client client) {
		return clientService.updateClient(client);
	}
}
