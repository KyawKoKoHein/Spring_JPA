package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.ExampleMatcher.StringMatcher;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class QbeTest {
	
	@Autowired
	MovieDao movieDao;

	@Test
	public void testMovieWithGenre() {
		Movie movie = new Movie();
		movie.setGenre("Action");
		movie.setYear(2018L);
		
		ExampleMatcher matcher = ExampleMatcher.matching().withStringMatcher(StringMatcher.STARTING);
		
		Example<Movie> example = Example.of(movie);
		
		List<Movie> movies = this.movieDao.findAll(example);
		
		movies.forEach(System.err::println);
	}
	
	@Test
	public void testMovieYearGt() {
		Movie movie = new Movie();
		movie.setYear(2018L);
		movie.setGenre("Drama");
		
		ExampleMatcher matcher = ExampleMatcher.matching().withIgnoreCase("genre");
		
		Example<Movie> example = Example.of(movie, matcher);
		
		List<Movie> movies = this.movieDao.findAll(example);
		
		movies.forEach(System.err::println);
	}
}
