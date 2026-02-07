package com.example.micro.proton.client.model;

import java.util.Date;
import java.util.regex.Matcher;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.springframework.beans.factory.annotation.Value;
//import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "pt_client")
public class Client {
	@Id
	private String id;
	//@NotEmpty(message = "oid is required")
	private String oid;
	//@NotEmpty(message = "orgName is required")
	//@Size(min = 3, max = 15, message = "orgname should be in minimum 3 characters")
	private String orgName;
	//@NotEmpty(message = "personName is required")
	//@Size(min = 3, max = 15,message = "personname should be in minimum 3 characters")
	private String personName;
	//@NotEmpty(message = "email is required")
	//@Email(message = "Email should be valid")
	private String email;
	////@NotEmpty(message = "industry is required")
	//@Size(min = 1, max = 60, message = "industry should be in minimum 1 character" )
	private String industry;
	//////@Size(min = 6, max = 12,message = "phone number should be in minimum 6 character and maximum 12 character")
	//@Pattern(regexp="([+,\\d]{10,12})" ,message="phone should be in number format")
	private String phone;
	//@Pattern(regexp = "((ftp|http|https):\\/\\/)?(www.)?(?!.*(ftp|http|https|www.))[a-zA-Z0-9_-]+(\\."
		//	+ "[a-zA-Z]+)+((\\/)[\\w#]+)*(\\/\\w+\\?[a-zA-Z0-9_]"
		//	+ "+=\\w+(&[a-zA-Z0-9_]+=\\w+)*)?$",message="site should be in www.xxxx.com or www.xxxxx.in format")
	private String site;
	//@Size(min = 15, max = 60 ,message = "Address should be minimum 15 characters")
	private String address;
	////@Size(min = 3, max = 15)
	private String notes;
	//@Value("${status.enabled:true}")
	private boolean status = true; 
	private String lastModifiedBy;
	private Date lastModifiedDate;
	private Date createdDate;
	private String createdBy;
	
	
	public Client() {
		super();
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getOid() {
		return oid;
	}
	public void setOid(String oid) {
		this.oid = oid;
	}
	public String getOrgName() {
		return orgName;
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}
	public String getPersonName() {
		return personName;
	}
	public void setPersonName(String personName) {
		this.personName = personName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getIndustry() {
		return industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getSite() {
		return site;
	}
	public void setSite(String site) {
		this.site = site;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}
	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}
	
	public Date getLastModifiedDate() {
		return lastModifiedDate;
	}
	public void setLastModifiedDate(Date lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	
	public Client(@NotEmpty(message = "orgName is required") String orgName,
			@NotEmpty(message = "personName is required") String personName,
			@NotEmpty(message = "email is required") String email,
			@NotEmpty(message = "industry is required") String industry, String phone, String site, String address,
			String notes, boolean status) {
		super();
		this.orgName = orgName;
		this.personName = personName;
		this.email = email;
		this.industry = industry;
		this.phone = phone;
		this.site = site;
		this.address = address;
		this.notes = notes;
		this.status = status;
	}
	public Client(int i, String string) {
		// TODO Auto-generated constructor stub
	}
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return false;
	}
	public void setPhone(Matcher matcher) {
		// TODO Auto-generated method stub
		
	}
	
	
}
