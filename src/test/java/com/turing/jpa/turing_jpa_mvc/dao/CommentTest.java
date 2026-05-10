package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.turing_jpa_mvc.model.entity.Comment;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class CommentTest {

	@Autowired
	MovieDao movieDao;

//	@Test
	public void testFetchMovies() {
		List<Movie> movies = this.movieDao.findAll();

		for (Movie movie : movies) {
			log.info("Movie => " + movie);
		}
	}

//	@Test
//	@Transactional
	public void testInsertComment() {
		Optional<Movie> movieResult = this.movieDao.findById(1L);
		Movie movie = movieResult.get();

		Comment c1 = new Comment();
		c1.setComment("Comment-1 for Movie-1");
		c1.setMovie(movie);
		movie.getComments().add(c1);

		Comment c2 = new Comment();
		c2.setComment("Comment-2 for Movie-1");
		c2.setMovie(movie);
		movie.getComments().add(c2);

		this.movieDao.save(movie);
	}

//	@Test
//	@Transactional
	public void testInsertMovieWithComment() {
		Movie movie = new Movie();
		movie.setTitle("Movie 5");

		Comment c1 = new Comment();
		c1.setComment("Comment-1 for Movie-1");
		c1.setMovie(movie);
		movie.getComments().add(c1);

		Comment c2 = new Comment();
		c2.setComment("Comment-2 for Movie-1");
		c2.setMovie(movie);
		movie.getComments().add(c2);

		this.movieDao.save(movie);
	}

//	@Test
//	@Transactional
	public void testUpdateComment() {
		Optional<Movie> movieResult = this.movieDao.findById(1L);
		Movie movie = movieResult.get();
		
		List<Comment> comments = movie.getComments();
		
		for(Comment comment: comments) {
			comment.setComment("Update " + comment.getComment());
		}

		this.movieDao.save(movie);
	}
	
	@Test
	@Transactional
	public void testDeleteComment() {
		Optional<Movie> movieResult = this.movieDao.findById(1L);
		Movie movie = movieResult.get();
		this.movieDao.delete(movie);
	}

//	@Test
//	@Transactional
	public void testSelect() {
		Optional<Movie> movieResult = this.movieDao.findById(1L);
		Movie movie = movieResult.get();

		System.err.println("Comment => " + movie.getComments());
		System.err.println("Another line");
	}
}
