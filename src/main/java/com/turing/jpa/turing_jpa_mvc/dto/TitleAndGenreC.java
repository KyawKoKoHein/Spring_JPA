package com.turing.jpa.turing_jpa_mvc.dto;

public class TitleAndGenreC {
	String title;
	String genre;
	
	public TitleAndGenreC(String title, String genre) {
		this.title = title;
		this.genre = genre;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}
	
	
}
