package com.turing.jpa.turing_jpa_mvc.service;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.turing.jpa.turing_jpa_mvc.dao.BookDao;
import com.turing.jpa.turing_jpa_mvc.dao.BookDaoTest;
import com.turing.jpa.turing_jpa_mvc.dto.BookDto;
import com.turing.jpa.turing_jpa_mvc.model.entity.Book;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class BookServiceTest {

	@MockitoBean
	BookDao bookDao;

	@Autowired
	BookService bookService;

	List<Book> books;

	@BeforeEach
	public void setup() {
		log.info("BeforeEach run test ");
		this.books = new ArrayList<>();
		
		Book b1 = new Book();
		b1.setId(1L);
		b1.setAuthor("Author 1");
		b1.setTitle("Title 1");
		b1.setDescription("Description 1");
		b1.setPrice(100L);
		this.books.add(b1);

		Book b2 = new Book();
		b2.setId(2L);
		b2.setAuthor("Author 2");
		b2.setTitle("Title 2");
		b2.setDescription("Description 2");
		b2.setPrice(200L);
		this.books.add(b2);
		
		Book b3 = new Book();
		b3.setId(3L);
		b3.setAuthor("Author 3");
		b3.setTitle("Title 3");
		b3.setDescription("Description 3");
		b3.setPrice(300L);
		this.books.add(b3);
	}

	@Test
	public void testGetAllBook() {
		Mockito.when(this.bookDao.findAll()).thenReturn(this.books);
		List<Book> booksByDao = this.bookDao.findAll();
		log.info("Book return from mock " + booksByDao.size());
		
		List<BookDto> books = this.bookService.getAllBook();
		log.info("Size " + books.size());
	}
}
