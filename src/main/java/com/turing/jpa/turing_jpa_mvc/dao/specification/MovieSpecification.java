package com.turing.jpa.turing_jpa_mvc.dao.specification;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

public class MovieSpecification {

	public static Specification<Movie> getAllMovieInYear(long year) {
		return (root, query, builder) -> {
			return builder.lessThan(root.get("year"), year);
		};
	}
}
