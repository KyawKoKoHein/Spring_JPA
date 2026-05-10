package com.turing.jpa.turing_jpa_mvc.controller.rest.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.turing.jpa.turing_jpa_mvc.dto.BookDto;

@RequestMapping("/api/movies")
public interface BookApi {
	@GetMapping
	List<BookDto> getAllBooks();
	
}
