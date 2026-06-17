package com.dexterBlaze.LMS.controller;

import com.dexterBlaze.LMS.dto.BookDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.service.impl.BookServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    private final BookServiceImpl bookService;

    @PostMapping("/add") //create
    public Result<Object> addBook(@RequestBody BookDto bookDto) {
        return bookService.addBook(bookDto);
    }

    @GetMapping("/id/{id}") //read
    public Result<Book> findByBookId(@PathVariable Long id) {
        return bookService.getBookByBookId(id);
    }

    @PutMapping("/id/{id}")
    public Result<Object> updateBookById(@PathVariable Long id, @RequestBody BookDto bookDto) {
        return bookService.updateBookById(id, bookDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/id/{id}")
    public Result<Object> deleteBookById(@PathVariable Long id) {
        return bookService.deleteBookById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/all")
    public Result<List<Book>> getAllBooks() {
        return bookService.getAllBooks();
    }
 }
