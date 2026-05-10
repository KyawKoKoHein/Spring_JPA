package com.turing.jpa.turing_jpa_mvc.model.entity;

import org.hibernate.annotations.Formula;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Name {
	@Column
	String firstName;
	
	@Column
	String lastName;
	
	@Formula(value = "CONCAT(first_name,\" \",last_name)")
	String fullName; 
}
