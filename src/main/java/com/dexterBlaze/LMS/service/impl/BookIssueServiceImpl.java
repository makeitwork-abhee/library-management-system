package com.dexterBlaze.LMS.service.impl;

import com.dexterBlaze.LMS.repository.BookIssueRepository;
import com.dexterBlaze.LMS.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class BookIssueServiceImpl {

    public final BookIssueRepository bookIssueRepository;

    public BookIssueServiceImpl(BookIssueRepository bookIssueRepository) {
        this.bookIssueRepository = bookIssueRepository;
    }
}