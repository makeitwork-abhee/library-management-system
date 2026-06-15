package com.dexterBlaze.LMS.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @Column(nullable = false, unique = true)
    private Long isbn;

    private String title;

    private String author;

    private String category;

    private Integer availableCopies;

    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
//    @JsonManagedReference("book-bookIssue")
    @JsonIgnore
    private List<BookIssue> bookIssues;
}