package com.dexterBlaze.LMS.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookIssue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate issueDate;

    private LocalDate returnDate;

    private String status;

    @ManyToOne
    @JoinColumn(name = "book_id")
//    @JsonBackReference("bookIssue-book")
    private Book book;

    @ManyToOne
    @JoinColumn(name = "member_id")
//    @JsonBackReference("bookIssue-member")
    private Member member;
}
