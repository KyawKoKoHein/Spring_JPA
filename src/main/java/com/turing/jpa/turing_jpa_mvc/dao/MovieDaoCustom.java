package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;

import com.querydsl.core.Tuple;
import com.turing.jpa.turing_jpa_mvc.dto.CountAndGenre;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

public interface MovieDaoCustom {
	
	List<Movie> findMovieWithActor(String fullName);

    List<Movie> findMovieOrderByYear();

    List<CountAndGenre> findMovieGroupByGenre();

    java.util.List<Tuple> getAllMovieWithIdName();

    List<Movie> findMovieWithGenreSubquery(String genre);

    List<Movie> findMoviesWithTitle(List<String> titles);

    Movie getFirstMovieByGenre(String genre);
}
