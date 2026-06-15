package com.dexterBlaze.LMS.service.impl;

import com.dexterBlaze.LMS.dto.BookDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.exception.BookNotFoundException;
import com.dexterBlaze.LMS.repository.BookRepository;
import com.dexterBlaze.LMS.service.BookService;
import com.dexterBlaze.LMS.utils.GenericMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    private final GenericMapper mapper;

    public BookServiceImpl(BookRepository bookRepository, GenericMapper mapper) {
        this.bookRepository = bookRepository;
        this.mapper = mapper;
    }

    public Result<Object> addBook(BookDto bookDto) {
        Result<Object> result = isValid(bookDto);

        if (result.getCode().equals("200")) {
            Book book = Book.builder().build();
            mapper.BookDtoToBook(bookDto, book);

            bookRepository.save(book);
            return new Result<>("201", "Book added successfully");
        } else {
            return result;
        }
    }

    public Result<Object> getBookByBookId(Long bookId) {
//        return bookRepository.findById(bookId)
//                .map(book -> new Result<>("200", "Book found: " + book.getTitle()))
//                .orElse(new Result<>("404", "Book not found for ID: " + bookId));
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent()) {
            return new Result<>("200", "Book found", book.get());
        } else {
            throw new BookNotFoundException("Book not found for ID: " + bookId);
        }
    }

    public Result<Object> updateBookById(Long id, BookDto bookDto) {
        Result<Object> bookObj = getBookByBookId(id);

        if (!isIsbnNotUnique(bookDto.getIsbn())) {
            Book book = (Book) bookObj.getData();
            mapper.BookDtoToBook(bookDto, book);

            bookRepository.save(book);
            return new Result<>("200", "Book updated successfully");
        } else {
            return new Result<>("400", "ISBN already exists");
        }
    }

    public Result<Object> deleteBookById(Long id) {
        Result<Object> bookObj = getBookByBookId(id); //will throw exception if book not found

        bookRepository.deleteById(id);
        return new Result<>("200", "Book deleted successfully");
    }

    public Result<List<Book>> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        if (books.isEmpty()) {
            return new Result<>("404", "No books found");
        } else {
            return new Result<>("200", "Books retrieved successfully", books);
        }
    }

    private Boolean isIsbnNotUnique(Long isbn) {
        return bookRepository.findByIsbn(isbn).isPresent();
    }

    private Result<Object> isValid(BookDto bookDto) {
        if (bookDto.getTitle() == null || bookDto.getTitle().isEmpty()) {
            return new Result<>("400", "Title is required");
        } else if (isIsbnNotUnique(bookDto.getIsbn())) {
            return new Result<>("400", "ISBN already exists");
        } else if (bookDto.getAvailableCopies() < 1) {
            return new Result<>("400", "Available copies must be at least 1");
        } else {
            return new Result<>("200", "Book details are valid");
        }
    }
}
