package com.turing.jpa.turing_jpa_mvc.dao;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.repository.CrudRepository;

import com.turing.jpa.turing_jpa_mvc.model.entity.Book;

public interface BookDao extends JpaRepository<Book, Long> {

}
