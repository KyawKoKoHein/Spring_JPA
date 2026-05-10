package com.turing.jpa.turing_jpa_mvc.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.turing.jpa.turing_jpa_mvc.common.Mapper;
import com.turing.jpa.turing_jpa_mvc.dao.BookDao;
import com.turing.jpa.turing_jpa_mvc.dto.BookDto;
import com.turing.jpa.turing_jpa_mvc.model.entity.Book;
import com.turing.jpa.turing_jpa_mvc.service.BookService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BookServiceImpl implements BookService {
    @Autowired
    Mapper mapper;
    
	@Autowired
	BookDao bookDao;

    BookServiceImpl(Mapper mapper) {
        this.mapper = mapper;
    }

	@Override
	public List<BookDto> getAllBook() {
		log.info("Book Service getAllBook started");
		List<Book> books = this.bookDao.findAll();
		return this.mapper.mapList(books, BookDto.class);
	}

}
