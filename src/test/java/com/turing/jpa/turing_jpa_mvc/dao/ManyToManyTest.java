package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.turing.jpa.turing_jpa_mvc.model.entity.Actor;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false) 
public class ManyToManyTest {
	
	@Autowired
	MovieDao movieDao;
	
	@Autowired
	ActorDao actorDao;

//	@Test
//	@Transactional
	public void testSetActorToMovie() {
		Movie movie = this.movieDao.findById(5L).get();
		
		Actor TomHank = this.actorDao.findById(1L).get();
//		Actor KKKH = this.actorDao.findById(3L).get();
		
		movie.getActors().add(TomHank);
//		movie.getActors().add(KKKH);
		
//		TomHank.getMovies().add(movie);
//		KKKH.getMovies().add(movie);
		
		this.movieDao.save(movie);
	}

	@Test
	@Transactional
	public void testMovieAllSelect() {
		List<Movie> movies = this.movieDao.findAll();
		for(Movie movie : movies) {
			log.info("Movie " + movie.getId() + " have " + movie.getActors().size());
		}
	}
	
	
}
