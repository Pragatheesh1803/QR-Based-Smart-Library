package com.spring.QrLibrary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.QrLibrary.model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

}
