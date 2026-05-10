package com.turing.jpa.turing_jpa_mvc.dao;


import java.util.List;
import java.util.SortedMap;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.turing.jpa.turing_jpa_mvc.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MoviePaginationTest {

	@Autowired
	MovieDao movieDao;

	@Autowired
	MovieDetailsDao movieDetailsDao;

//	@Test
	public void testFindByYear() {
		PageRequest page = PageRequest.of(0, 5);
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
		
	}
	
	@Test
	public void testFindByYearWithSorting() {
		PageRequest page = PageRequest.of(2, 8, Sort.by("year"));
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
		
	}
}
