package com.dexterBlaze.LMS.service.impl;

import com.dexterBlaze.LMS.repository.BookIssueRepository;
import com.dexterBlaze.LMS.repository.BookRepository;
import com.dexterBlaze.LMS.utils.GenericMapper;
import org.springframework.stereotype.Service;

@Service
public class BookIssueServiceImpl {

    public final BookIssueRepository bookIssueRepository;
    public final GenericMapper mapper;

    public BookIssueServiceImpl(BookIssueRepository bookIssueRepository, GenericMapper mapper) {
        this.bookIssueRepository = bookIssueRepository;
        this.mapper = mapper;
    }
}