package com.azam.bookcurd.repository;

import com.azam.bookcurd.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository  extends JpaRepository<Book,Integer> {
}
