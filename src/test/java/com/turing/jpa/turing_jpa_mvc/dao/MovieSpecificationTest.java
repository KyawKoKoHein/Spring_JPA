package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.turing_jpa_mvc.dao.specification.MovieSpecification;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieSpecificationTest {

	@Autowired
	MovieDao movieDao;
	
	@Test
	public void testMovieInYear() {
		List<Movie> movies = this.movieDao.findAll(MovieSpecification.getAllMovieInYear(2018));
		movies.forEach(System.err::println);
	}
}
