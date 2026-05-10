package com.turing.jpa.turing_jpa_mvc.model.entity;

import java.util.HashMap;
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
public class Actor extends Human {

	@ToString.Exclude
	@JsonIgnore
	@ManyToMany(
			fetch = FetchType.LAZY, 
			cascade = { CascadeType.MERGE, CascadeType.PERSIST }, 
			mappedBy = "actors"
			)
	private Set<Movie> movies = new HashSet<Movie>();
	
	public Set<Movie> getMovies(){
		return movies;
	}
	
	public void setMovies(Set<Movie> movies) {
		this.movies = movies;
	}

	@Override
	public String toString() {
		return "Actor [firstName=" + firstName + ", lastName=" + lastName + ", birthday=" + birthday + ", gender="
				+ gender + ", id=" + id + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + "]";
	}

}
