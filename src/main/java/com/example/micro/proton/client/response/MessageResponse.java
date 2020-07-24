package com.example.micro.proton.client.response;

public class MessageResponse <Result>{
	private Result result;
	private String message;
	private String status; 
	
	
	public MessageResponse(String message, String status) {
	    this.message = message;
	    this.status = status;
	  }
	
	public MessageResponse() {
		// TODO Auto-generated constructor stub
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getStatus() {
		return status;
	}

	public static void setStatus(String status) {
	}

	public Result getResult() {
		return result;
	}

	public void setResult(Result result) {
		this.result = result;
	}

}

