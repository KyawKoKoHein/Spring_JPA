package com.turing.jpa.turing_jpa_mvc.dao.impl;

import java.util.List;
import org.springframework.stereotype.Repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQuery;
import com.turing.jpa.turing_jpa_mvc.dao.MovieDaoCustom;
import com.turing.jpa.turing_jpa_mvc.dto.CountAndGenre;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;
import com.turing.jpa.turing_jpa_mvc.model.entity.QActor;
import com.turing.jpa.turing_jpa_mvc.model.entity.QMovie;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class MovieDaoImpl implements MovieDaoCustom {
	
	@PersistenceContext
	private EntityManager em;

	@Override
	public List<Movie> findMovieWithActor(String fullName) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		final QActor actor = QActor.actor;

		return query.from(movie).innerJoin(movie.actors, actor).where(actor.fullName.contains(fullName)).fetch();
	}

	@Override
	public List<Movie> findMovieOrderByYear() {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query.from(movie).orderBy(movie.year.desc()).fetch();
	}

	@Override
	public List<CountAndGenre> findMovieGroupByGenre() {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query.select(Projections.constructor(CountAndGenre.class, movie.count(), movie.genre)).from(movie)
				.groupBy(movie.genre).fetch();
	}

	@Override
	public List<Tuple> getAllMovieWithIdName() {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query.select(movie.id, movie.title).from(movie).fetch();
	}

	@Override
	public List<Movie> findMovieWithGenreSubquery(String genre) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;

		return query.from(movie)
				.where(movie.id.in(JPAExpressions.select(movie.id).from(movie).where(movie.genre.eq(genre)))).fetch();
	}

	@Override
	public List<Movie> findMoviesWithTitle(List<String> titles) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		BooleanBuilder builder = new BooleanBuilder();
		
		for(String title: titles) {
			builder.or(movie.title.contains(title));
		}
		
		return query.from(movie).where(builder).fetch();
	}

	@Override
	public Movie getFirstMovieByGenre(String genre) {
		final JPAQuery<Movie> query = new JPAQuery<>(em);
		final QMovie movie = QMovie.movie;
		return query.from(movie).where(movie.genre.eq(genre)).fetchFirst();
	}

}
