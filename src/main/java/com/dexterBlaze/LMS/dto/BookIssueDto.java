package com.dexterBlaze.LMS.dto;

import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.Member;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookIssueDto {
    private LocalDate issueDate;

    private LocalDate returnDate;

    private String status;

    private Book book;

    private Member member;
}
