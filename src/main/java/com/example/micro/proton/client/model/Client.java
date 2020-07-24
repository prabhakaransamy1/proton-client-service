package com.example.micro.proton.client.model;

import javax.validation.constraints.NotEmpty;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.format.annotation.DateTimeFormat;
@Document(collection = "pt_client")
public class Client {
	@Id
	private String id;
	@NotEmpty(message = "oid is required")
	private String oid;
	@NotEmpty(message = "orgName is required")
	private String orgName;
	@NotEmpty(message = "personName is required")
	private String personName;
	@NotEmpty(message = "email is required")
	private String email;
	@NotEmpty(message = "industry is required")
	private String industry;
	private String phone;
	private String site;
	private String address;
	private String notes;
	@NotEmpty(message = "status is required")
	private Boolean active;
	private String lastModifiedBy;
	@DateTimeFormat(pattern = "MM/dd/yyyy HH:mm:ss")
	private String lastModifiedDate;
	@NotEmpty(message = "createdBy is required")
	private String createdBy;
	@NotEmpty(message = "createdDate is required")
	@DateTimeFormat(pattern = "MM/dd/yyyy HH:mm:ss")
	private String createdDate;
	
	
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
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	public String getLastModifiedBy() {
		return lastModifiedBy;
	}
	public void setLastModifiedBy(String lastModifiedBy) {
		this.lastModifiedBy = lastModifiedBy;
	}
	public String getLastModifiedDate() {
		return lastModifiedDate;
	}
	public void setLastModifiedDate(String lastModifiedDate) {
		this.lastModifiedDate = lastModifiedDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public Client(@NotEmpty(message = "orgName is required") String orgName,
			@NotEmpty(message = "personName is required") String personName,
			@NotEmpty(message = "email is required") String email,
			@NotEmpty(message = "industry is required") String industry, String phone, String site, String address,
			String notes, @NotEmpty(message = "status is required") Boolean active) {
		super();
		this.orgName = orgName;
		this.personName = personName;
		this.email = email;
		this.industry = industry;
		this.phone = phone;
		this.site = site;
		this.address = address;
		this.notes = notes;
		this.active = active;
	}
	
	
}
