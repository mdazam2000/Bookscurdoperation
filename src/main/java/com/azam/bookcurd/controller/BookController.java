package com.azam.bookcurd.controller;

import com.azam.bookcurd.entity.Book;
import com.azam.bookcurd.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService service;

    @PostMapping
    public Book addBook(@RequestBody Book b){
        return service.saveBook(b);
    }
    @GetMapping("/{id}")
    public  Book getById(@PathVariable int id){
    return service.getBookById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id){
        service.deleteBook(id);
        return "Deleted Successfully";
    }
    @PutMapping("/{id}")
    public Book update(@PathVariable int id , @RequestBody Book b){
        return service.updateBook(id,b);
    }

}
