package com.turing.jpa.turing_jpa_mvc.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.jpa.turing_jpa_mvc.common.Mapper;
import com.turing.jpa.turing_jpa_mvc.controller.rest.exception.NotFoundException;
import com.turing.jpa.turing_jpa_mvc.dao.ActorDao;
import com.turing.jpa.turing_jpa_mvc.dao.MovieDao;
import com.turing.jpa.turing_jpa_mvc.dto.ActorDto;
import com.turing.jpa.turing_jpa_mvc.dto.MovieDto;
import com.turing.jpa.turing_jpa_mvc.model.entity.Actor;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;
import com.turing.jpa.turing_jpa_mvc.model.entity.MovieDetails;
import com.turing.jpa.turing_jpa_mvc.service.MovieService;

import jakarta.transaction.Transactional;

@Service
public class MovieServiceImpl implements MovieService {

	@Autowired
	MovieDao movieDao;

	@Autowired
	ActorDao actorDao;

	@Autowired
	Mapper mapper;

	@Override
	public List<MovieDto> getAllMovies() {
		List<Movie> movies = this.movieDao.getAllMovie();
		return mapper.mapList(movies, MovieDto.class);
	}

	@Override
	public MovieDto getMovieById(Long movieId) {
		Optional<Movie> movie = this.movieDao.findById(movieId);

		System.err.println("Response from MovieDao => " + movie);
		System.err.println("MovieDao proxy class: " + movieDao.getClass().getName());

		if (movie.isPresent()) {
			return mapper.map(movie.get(), MovieDto.class);
		} else {
			return null;
		}
	}

	@Override
	public MovieDto saveMovie(MovieDto movieDto) {
		Movie movie = this.mapper.map(movieDto, Movie.class);

		MovieDetails movieDetails = movie.getMovieDetails();
		movieDetails.setMovie(movie);

		movie = this.movieDao.save(movie);

		MovieDto result = this.mapper.map(movie, MovieDto.class);
		return result;
	}

	@Override
	public MovieDto updateMovie(MovieDto movieDto) throws NotFoundException {
		Optional<Movie> movieResult = this.movieDao.findById(movieDto.getId());

		if (movieResult.isPresent()) {
			Movie movie = movieResult.get();
			movie.setGenre(movieDto.getGenre());
			movie.setTitle(movieDto.getTitle());
			movie.setYear(movieDto.getYear());

			MovieDetails movieDetails = movie.getMovieDetails();
			movieDetails.setDetails(movieDto.getMovieDetails().getDetails());
			movieDetails.setMovie(movie);

			this.movieDao.save(movie);
			return mapper.map(movie, MovieDto.class);
		} else {
			throw new NotFoundException("Movie Id " + movieDto.getId() + " Not found");
		}

	}

	@Override
	public MovieDto deleteMovieById(Long movieId) throws NotFoundException {
		Optional<Movie> movieResult = this.movieDao.findById(movieId);

		if (movieResult.isPresent()) {
			Movie movie = movieResult.get();

			this.movieDao.deleteById(movieId);

			MovieDto dto = this.mapper.map(movie, MovieDto.class);
			return dto;

		} else {
			throw new NotFoundException("Movie Id " + movieId + " Not found");
		}

	}

	@Override
	@Transactional
	public List<ActorDto> getActorsInMovie(Long movieId) throws NotFoundException {
		Optional<Movie> movieResult = this.movieDao.findById(movieId);

		if (movieResult.isPresent()) {
			Movie movie = movieResult.get();

			Set<Actor> actors = movie.getActors();

			ArrayList<Actor> actorList = new ArrayList<>();
			for (Actor actor : actors) {
				actorList.add(actor);
			}

			return this.mapper.mapList(actorList, ActorDto.class);

		} else {
			throw new NotFoundException("Movie Id " + movieId + " Not found");
		}
	}

	@Override
	@Transactional
	public ActorDto assignActorToMovie(Long movieId, Long actorId) throws NotFoundException {
		Optional<Movie> movieResult = this.movieDao.findById(movieId);

		if (movieResult.isPresent()) {

			Optional<Actor> actorResult = this.actorDao.findById(actorId);

			if (actorResult.isPresent()) {
				Movie movie = movieResult.get();
				Actor actor = actorResult.get();
				
				movie.getActors().add(actor);
				actor.getMovies().add(movie);
				
				this.movieDao.save(movie);
				return this.mapper.map(actor, ActorDto.class);
						
			} else {
				throw new NotFoundException("Actor Id " + movieId + " Not found");
			}

		} else {
			throw new NotFoundException("Movie Id " + movieId + " Not found");
		}
	}
}
