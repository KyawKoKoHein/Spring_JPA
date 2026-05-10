package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.querydsl.core.Tuple;
import com.turing.jpa.turing_jpa_mvc.dto.CountAndGenre;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieQueryDslTest {

	@Autowired
	MovieDao movieDao;
	
//	@Test
	public void testMovieByYear() {
		List<Movie> movies = this.movieDao.findByYear(2018L);
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieByGenre() {
		Movie movie = this.movieDao.getFirstMovieByGenre("Action");
		
		System.err.println("Movie => " + movie);
	}
	
//	@Test
	public void testMovieByYearAndGenre() {
		List<Movie> movies = this.movieDao.findByYearAndGenre(2018L,"Action");
		
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieWithActor() {
		List<Movie> movies = this.movieDao.findMovieWithActor("Tom");
		
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieOrderByYear() {
		List<Movie> movies = this.movieDao.findMovieOrderByYear();
		
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieGroupByGenre() {
		List<CountAndGenre> movies = this.movieDao.findMovieGroupByGenre();
		
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieProjection() {
		List<Tuple> movies = this.movieDao.getAllMovieWithIdName();
		
		movies.forEach(System.err::println);
	}
	
	@Test
	public void testMovieWithTitle() {
		List<String> titles = new ArrayList<>();
		titles.add("Movie 2");
		titles.add("Movie 4");
		
		List<Movie> movies = this.movieDao.findMoviesWithTitle(titles);
		movies.forEach(System.err::println);
	}
}
