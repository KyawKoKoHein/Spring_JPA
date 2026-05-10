package com.turing.jpa.turing_jpa_mvc.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class BookDto {

	Long id;
	
	@NotNull
	@NotEmpty(message="{required.book.title}")
	@Size(min=3, max=20, message="{size.book.title}")
	private String title;
	
	@NotNull
	@NotEmpty(message="{required.book.author}")
	private String author;
	
	@NotNull
	@NotEmpty(message="{required.book.description}")
	private String description;
	
	@NotNull
	@NotEmpty(message="{required.book.price}")
	private String price;
}
