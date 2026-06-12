package com.dexterBlaze.LMS.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private Long phoneNumber;

    private Long memberCode;

    @OneToMany(mappedBy = "member")
    @JsonManagedReference
    private List<BookIssue> bookIssues;
}