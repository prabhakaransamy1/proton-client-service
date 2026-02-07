package com.example.micro.proton.client.response;


import java.util.List;

import com.example.micro.proton.client.model.Client;

public class ClientResponse {
	private String status;
	private String messages;
	private Client client;
	

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Client getClient() {
		return client;
	}
	public void setClient(Client client) {
		this.client = client;
	}

	public ClientResponse(String status, List<Client> client2) {
		// TODO Auto-generated constructor stub
	}
	public String getMessages() {
		return messages;
	}
	public void setMessages(String messages) {
		this.messages = messages;
	}
	public ClientResponse(String messages, Client client) {
		super();
		this.messages = messages;
		this.client = client;
	}
	public ClientResponse(String status) {
		super();
		this.status = status;
	}
	public ClientResponse(String status, String messages, Client client) {
		super();
		this.status = status;
		this.messages = messages;
		this.client = client;
	}
	public ClientResponse(String status, String messages) {
		super();
		this.status = status;
		this.messages = messages;
	}
	
	
}