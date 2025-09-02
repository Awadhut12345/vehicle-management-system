package com.soft.entity;

import javax.print.attribute.standard.DateTimeAtCompleted;



import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity
public class Vehical {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@NotNull
	private long id;
	private String registerationNumber;
	private String vName;
	private String color;
	
//	@Enumerated(EnumType.STRING)
//	private Type type;
//	
	private DateTimeAtCompleted associationActivatedAt;
	private DateTimeAtCompleted associatedDeactivetedAt;
	//private Resident resident;
	
	
//	public enum Type {
//		car,
//		moped,
//		bike
//	}
	
}
