package com.turing.jpa.turing_jpa_mvc.dto;

public class CountAndGenre {

	Long count;
	String genre;
	
	public CountAndGenre(Long count, String genre) {
		this.count = count;
		this.genre = genre;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	@Override
	public String toString() {
		return "CountAndGenre [count=" + count + ", genre=" + genre + "]";
	}
	
	
}
