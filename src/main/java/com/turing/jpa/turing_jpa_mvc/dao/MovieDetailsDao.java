package com.turing.jpa.turing_jpa_mvc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turing.jpa.turing_jpa_mvc.model.entity.MovieDetails;

@Repository
public interface MovieDetailsDao extends JpaRepository<MovieDetails, Long> {

}
