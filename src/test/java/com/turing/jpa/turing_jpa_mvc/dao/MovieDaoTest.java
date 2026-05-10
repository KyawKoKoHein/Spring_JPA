package com.turing.jpa.turing_jpa_mvc.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;
import com.turing.jpa.turing_jpa_mvc.model.entity.MovieDetails;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MovieDaoTest {

	@Autowired
	MovieDao movieDao;

	@Autowired
	MovieDetailsDao movieDetailsDao;

	@Test
	public void testInsertMovie() {
		
		for(int i=8; i<20; i++) {
			Movie movie = new Movie();
			movie.setTitle("Movie " + i);
			movie.setGenre("Action");
			movie.setYear(2018L);

			MovieDetails movieDetails = new MovieDetails();
			movieDetails.setDetails("Movie Details for Movie " + i);

			movie.setMovieDetails(movieDetails);
			movieDetails.setMovie(movie);

			this.movieDao.save(movie);

//			this.movieDetailsDao.save(movieDetails);

			assertNotNull(movie.getId());

			log.info("Movie " + movie);
			log.info("Movie Details " + movieDetails);
		}		
	}
	
//	@Test
	public void testUpdateMovie() {
		Optional<Movie> movieResult = this.movieDao.findById(3L);
		Movie movie = movieResult.get();
		
		movie.getMovieDetails().setDetails("Movie Details for Movie 3 Update");
		
		this.movieDao.save(movie);
	}
	
//	@Test
	public void testDeleteMovie() {
		Optional<Movie> movieResult = this.movieDao.findById(3L);
		Movie movie = movieResult.get();
		
		this.movieDao.delete(movie);
	}

//	@Test
	public void getMovieDataById() {
		Optional<Movie> movieResult = this.movieDao.findById(1L);
		Movie movie = movieResult.get();
		assertEquals("Movie 1", movie.getTitle());

		log.info("Movie => " + movie);
		log.info("Movie Detail => " + movie.getMovieDetails());
	}

//	@Test
	public void testAllMovies() {
		List<Movie> movies = this.movieDao.findAll();

		for (Movie movie : movies) {
			log.info("Movie => " + movie);
			log.info("Movie Detail => " + movie.getMovieDetails());
		}
	}
}
