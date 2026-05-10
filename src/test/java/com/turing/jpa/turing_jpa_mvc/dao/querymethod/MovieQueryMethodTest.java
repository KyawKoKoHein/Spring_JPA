package com.turing.jpa.turing_jpa_mvc.dao.querymethod;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.turing_jpa_mvc.dao.MovieDao;
import com.turing.jpa.turing_jpa_mvc.dao.MovieDetailsDao;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MovieQueryMethodTest {

	@Autowired
	MovieDao movieDao;

	@Autowired
	MovieDetailsDao movieDetailsDao;

//	@Test
	public void testFindByYear() {
		List<Movie> movies = this.movieDao.findByYear(2023L);

		movies.forEach(System.err::println);
	}

//	@Test
	public void testFindByYearAndGenre() {
		List<Movie> movies = this.movieDao.findByYearAndGenre(2023L, "Action");

		movies.forEach(System.err::println);
	}

//	@Test
	public void testFindByYearOrGenre() {
		List<Movie> movies = this.movieDao.findByYearOrGenre(2023L, "Fantasy");

		movies.forEach(System.err::println);
	}

//	@Test
	public void testFindByGenreOrderByYear() {
		List<Movie> movies = this.movieDao.findByGenreOrderByYear("Action");

		movies.forEach(System.err::println);
	}

//	@Test
	public void testFindByGenreIn() {
		List<String> genres = new ArrayList<>();
		genres.add("Horror");
		genres.add("Action");
		List<Movie> movies = this.movieDao.findByGenreIn(genres);
		movies.forEach(System.err::println);
	}

//	@Test
	public void testFindByTitleIgnoreCase() {
		List<Movie> movies = this.movieDao.findByTitleIgnoreCase("Movie 4");

		movies.forEach(System.err::println);
	}

//	@Test
	public void testfindDistinctMovieByGenre() {
		List<Movie> movies = this.movieDao.findDistinctMovieByGenre("Action");

		movies.forEach(System.err::println);
	}

//	@Test
	public void testCountByGenre() {
		Integer count = this.movieDao.countByGenre("Action");
		System.err.println("Count " + count);

		long total = this.movieDao.count();
		System.err.println("Total movie " + total);
	}

//	@Test
	public void testExistMovieByGenre() {
		boolean exist = this.movieDao.existsMovieByGenre("Drama");

		System.err.println("Exist " + exist);
	}
	
//	@Test
	public void testMovieTitleContains() {
		List<Movie> movies = this.movieDao.findByTitleContains("movie");

		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieTitleLike() {
		List<Movie> movies = this.movieDao.findByTitleLike("movie%");

		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieByYearJPAQuery() {
		List<Movie> movies = this.movieDao.findMovieByYear(2021L);
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieByYearJPAQueryNative() {
		List<Movie> movies = this.movieDao.findMovieByYearNative(2023L);
		movies.forEach(System.err::println);
	}

}
