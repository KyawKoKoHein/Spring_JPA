package com.turing.jpa.turing_jpa_mvc.model.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
public class Director extends Human {

	@ToString.Exclude
	@JsonIgnore
	@ManyToMany(fetch = FetchType.LAZY,
				cascade = {
						CascadeType.MERGE,
						CascadeType.PERSIST
				},
				mappedBy = "directors")
	private Set<Movie> movies = new HashSet<>();
	
	
}
