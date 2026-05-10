package com.turing.jpa.turing_jpa_mvc.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.turing.jpa.turing_jpa_mvc.dto.MovieidCommentCount;
import com.turing.jpa.turing_jpa_mvc.model.entity.Comment;

@Repository
public interface CommentDao extends JpaRepository<Comment, Long> {

	@Query("SELECT cm.movie.id, COUNT(*) FROM Comment cm GROUP BY cm.movie")
	List<MovieidCommentCount> getNoOfCommentByMovieId();
}
