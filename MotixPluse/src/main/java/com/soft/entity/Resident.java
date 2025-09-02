package com.soft.entity;

import java.util.ArrayList;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Resident {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String fName;
	private String lName;
	private String flatNo;
	private long mobileNo;
	private String email;

	@Enumerated(EnumType.STRING)
	private ResidentType residentType;
	
	private ArrayList<String> vehicalList;

	public enum ResidentType {
		TENANT,
		OWNER
	}

	public Resident(int id, String fName, String lName, String flatNo, long mobileNo, String email,
			ArrayList<String> vehicalList) {
		super();
		this.id = id;
		this.fName = fName;
		this.lName = lName;
		this.flatNo = flatNo;
		this.mobileNo = mobileNo;
		this.email = email;
		this.vehicalList = vehicalList;
	}

	public Resident() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public String getFlatNo() {
		return flatNo;
	}

	public void setFlatNo(String flatNo) {
		this.flatNo = flatNo;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public ArrayList<String> getVehicalList() {
		return vehicalList;
	}

	public void setVehicalList(ArrayList<String> vehicalList) {
		this.vehicalList = vehicalList;
	}

}
