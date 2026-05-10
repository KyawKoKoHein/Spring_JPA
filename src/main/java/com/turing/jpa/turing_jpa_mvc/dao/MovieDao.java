package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.querydsl.core.Tuple;
import com.turing.jpa.turing_jpa_mvc.dto.CountAndGenre;
import com.turing.jpa.turing_jpa_mvc.dto.TitleAndGenre;
import com.turing.jpa.turing_jpa_mvc.dto.TitleAndGenreC;
import com.turing.jpa.turing_jpa_mvc.dto.TitleGenre;
import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import jakarta.transaction.Transactional;

@Repository
public interface MovieDao extends JpaRepository<Movie, Long>, JpaSpecificationExecutor<Movie>, MovieDaoCustom {
	
	List<Movie> findByYear(Long year);
	List<Movie> findByYearAndGenre(Long year, String genre);
	List<Movie> findByYearOrGenre(Long year, String genre);
	
	List<Movie> findByTitleIgnoreCase(String title);
	List<Movie> findByTitleContains(String title);
	List<Movie> findByTitleLike(String title);
	
	List<Movie> findByGenreOrderByYear(String genre);
	List<Movie> findByGenreIn(List<String> genres);
	List<Movie> findDistinctMovieByGenre(String genre);
	Integer countByGenre(String genre);
	boolean existsMovieByGenre(String genre);
	Movie getFirstMovieByGenre(String genre);
	List<Movie> findMovieWithActor(String fullName);
	List<Movie> findMovieOrderByYear();
	List<CountAndGenre> findMovieGroupByGenre();
	List<Tuple> getAllMovieWithIdName();
	List<Movie> findMovieWithGenreSubquery(String genre);
	List<Movie> findMoviesWithTitle(List<String> titles);
	
	@Query("From Movie m where year =?1")
	List<Movie> findMovieByYear(Long year);
	
	@Query(value = "Select * from Movie m where year =?1", nativeQuery = true	)
	List<Movie> findMovieByYearNative(Long year);
	
	@Query("SELECT m FROM Movie m")
	List<Movie> getAllMovie();
	
	@Query("SELECT m FROM Movie m WHERE m.genre=?1")
	List<Movie> findAllMovieWithGenre(String genre);
	
	@Query("SELECT COUNT(m) FROM Movie m Where m.genre=?1")
	Long findMovieCountWithGenre(String genre);
	
	@Query("SELECT m.title As title, m.genre As genre FROM Movie m")
	List<TitleAndGenre> findAllMovieWithTitleAndGenre();
	
	@Query("SELECT m.title As title, m.genre As genre FROM Movie m")
	List<TitleGenre> findAllMovieWithTitleAndGenreWithClassProjection();
	
	@Query("SELECT m FROM Movie m WHERE m.year > ?1")
	Long findMovieWithYearGt(Long year);
	
	@Query("SELECT m.title AS title, m.genre As genre FROM Movie m")
	List<TitleAndGenreC> findAllMovieWithTitleAndGenreC();
	
	@Query("SELECT m FROM Movie m JOIN m.actors a WHERE a.fullName = ?1")
	List<Movie> findAllMovieWithActorIN(String fullName);
	
	@Query("SELECT m FROM Movie m LEFT JOIN m.actors a ")
	List<Movie> findAllMovieWithAcotorInLeftJoin();
	
	@Transactional
	@Modifying
	@Query("UPDATE Movie m SET m.genre=?2 WHERE id=?1")
	int updateGenreByMovieId(Long id, String genre);
	
	@Transactional
	@Modifying
	@Query("DELETE FROM Movie m WHERE m.id=?1")
	int deleteMovieId(Long id);
	
	@Transactional
	@Modifying
	@Query("INSERT Movie(title) VALUES (:title1), (:title2)")
	int insertMovie(String title1, String title2);
}
