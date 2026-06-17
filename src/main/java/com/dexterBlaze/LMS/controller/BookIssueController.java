package com.dexterBlaze.LMS.controller;

import com.dexterBlaze.LMS.dto.BookIssueDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.BookIssue;
import com.dexterBlaze.LMS.service.impl.BookIssueServiceImpl;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookIssue")
public class BookIssueController {
    private final BookIssueServiceImpl bookIssueService;

    public BookIssueController(BookIssueServiceImpl bookIssueService) {
        this.bookIssueService = bookIssueService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/issue")
    public Result<BookIssue> issueBook(@RequestBody BookIssueDto bookIssueDto) {
        return bookIssueService.issueBook(bookIssueDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/return/id/{issueId}")
    public Result<BookIssueDto> returnBook(@PathVariable Long issueId) {
        return bookIssueService.returnBook(issueId);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/activeIssues")
    public Result<List<BookIssue>> activeIssues() {
        return bookIssueService.activeIssues();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/issuedBooks")
    public Result<List<Book>> issuedBooks(){
        return bookIssueService.memberIssuedBooks();
    }
}