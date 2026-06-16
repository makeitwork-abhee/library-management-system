package com.dexterBlaze.LMS.dto;

import com.dexterBlaze.LMS.entity.BookIssue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDto {

    private Long isbn;

    private String title;

    private String author;

    private String category;

    private Integer availableCopies;
}
