package com.dexterBlaze.LMS.service;

import com.dexterBlaze.LMS.dto.BookIssueDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.BookIssue;

import java.util.List;

public interface BookIssueService {
    Result<BookIssue> issueBook(BookIssueDto issueDto);

    Result<BookIssueDto> returnBook(Long bookIssueId);
    Result<List<BookIssue>> activeIssues();
    Result<List<Book>> memberIssuedBooks();
}
