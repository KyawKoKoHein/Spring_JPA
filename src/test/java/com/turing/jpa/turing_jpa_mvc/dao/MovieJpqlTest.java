package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.jpa.turing_jpa_mvc.dto.MovieidCommentCount;
import com.turing.jpa.turing_jpa_mvc.dto.TitleAndGenre;
import com.turing.jpa.turing_jpa_mvc.dto.TitleAndGenreC;
import com.turing.jpa.turing_jpa_mvc.dto.TitleGenre;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieJpqlTest {
	
	@Autowired
	MovieDao movieDao;
	
	@Autowired
	CommentDao commentDao;
	

//	@Test
	public void testGetAll() {
		List<Movie> movies = this.movieDao.getAllMovie();
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testGetAllWithGenre() {
		List<Movie> movies = this.movieDao.findAllMovieWithGenre("Action");
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testGetAllCountWithGenre() {
		long count = this.movieDao.findMovieCountWithGenre("Drama");
		System.err.println("Count " + count);
	}
	
//	@Test
	public void testFindMovieWithTitleAndGenre() {
		List<TitleAndGenre> movies = this.movieDao.findAllMovieWithTitleAndGenre();

		for(TitleAndGenre data:movies) {
			log.info("Title " + data.getTitle() + " genre "+data.getGenre());
		}
	}
	
//	@Test
	public void testFindMovieWithTitleAndGenreWithClassBasedProjection() {
		List<TitleGenre> movies = this.movieDao.findAllMovieWithTitleAndGenreWithClassProjection();

		for(TitleGenre data:movies) {
			System.err.println("Title " + data.title() + " genre "+data.genre());
		}
	}
	
//	@Test
	public void testFindAllMovieWithTitleAndGenreClass() {
		List<TitleAndGenreC> movies = this.movieDao.findAllMovieWithTitleAndGenreC();
		
		for(TitleAndGenreC data : movies) {
			System.err.println("Title " + data.getTitle() +  " genre " + data.getGenre());
		}
	}
	
//	@Test
	public void testFindAllMovieWithActorIN() {
		List<Movie> movies = this.movieDao.findAllMovieWithActorIN("Kyaw Ko Ko Hein");
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testFindAllMovieWithAcotorInLeftJoin() {
		List<Movie> movies = this.movieDao.findAllMovieWithAcotorInLeftJoin();
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testJpqlGroupBY() {
		List<MovieidCommentCount> items = this.commentDao.getNoOfCommentByMovieId();
		
		for (MovieidCommentCount data: items) {
			System.err.println("Movie Id " + data.movieId()+ " Count " + data.commentCount());
		}
	}
	
//	@Test
	public void testUpdateQuery() {
		int count = this.movieDao.updateGenreByMovieId(11L, "Comedy");
		System.err.println("Movie Updated " + count);
	}
	
//	@Test
	public void testDeleteQuery() {
		int count = this.movieDao.deleteMovieId(11L);
		System.err.println("Movie Deleted " + count);
	}
	
	@Test
	public void testInsertMovie() {
		int count = this.movieDao.insertMovie("title new 1", "title new 2");
		System.err.println("Movie Inserted " + count);
	}
}
