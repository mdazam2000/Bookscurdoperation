package com.azam.bookcurd.service;

import com.azam.bookcurd.entity.Book;
import com.azam.bookcurd.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BookService {
    @Autowired
    private BookRepository repo;

    public Book saveBook(Book b){
        return repo.save(b);

        }

        public List<Book> getAllBooks(){
            return repo.findAll();
        }

        public Book getBookById(int id){
            return repo.findById(id).orElse(null);
        }

        public void deleteBook(int id){
            repo.deleteById(id);
        }
        public  Book updateBook(int id ,Book newBook){
        Book oldBook = repo.findById(id).orElse (null);

        if (oldBook!=null){
            oldBook.setTitle(newBook.getTitle());
            oldBook.setAuthor(newBook.getAuthor());
            oldBook.setPrice(newBook.getPrice());
            return repo.save(oldBook);
        }
        return null;
        }

    }




