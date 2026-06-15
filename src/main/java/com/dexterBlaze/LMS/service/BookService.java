package com.dexterBlaze.LMS.service;

import com.dexterBlaze.LMS.dto.BookDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Book;

import java.util.List;

public interface BookService {
    Result<Object> addBook(BookDto bookDto);
    Result<Object> getBookByBookId(Long bookId);
    Result<Object> updateBookById(Long id, BookDto bookDto);
    Result<Object> deleteBookById(Long id);
    Result<List<Book>> getAllBooks();

}
