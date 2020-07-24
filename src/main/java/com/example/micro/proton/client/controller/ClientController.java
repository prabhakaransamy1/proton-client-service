package com.example.micro.proton.client.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.micro.proton.client.model.Client;
import com.example.micro.proton.client.repository.ClientRepository;


@RestController
@RequestMapping("/")
public class ClientController {
	@Autowired
	ClientRepository clientRepository;
	
	
//	@PostMapping("/add") 
//	public ResponseEntity<Object> addOrg(@Valid @RequestBody  ContentRequest contentRequest) throws IOException {
//					
//		
//		
//		
//		
//		
//		            User user=restTemplate.getForObject("http://localhost:9000/user/api/userdetail?id=5f17d2b3647d78013eb3a473",User.class);
//		            Content content = new Content(contentRequest.getStatus(),contentRequest.getFieldsout( ));
//		            String time = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(Calendar.getInstance().getTime()); 
//		   
//                
//		            List<User> user_ref=new ArrayList();
//		            user_ref.add(user);
//		            content.setUser(user_ref);
//		         
//		            
//		            content.setStatus(contentRequest.getStatus());
//		            content.setFieldsout(contentRequest.getFieldsout());
//		            contentRepo.save(content);
//		            return ResponseEntity.ok(new ContentResponse(AppConstants.OK.getCode(),content));
//		          
//	}

}
