package com.dexterBlaze.LMS.dto;

import com.dexterBlaze.LMS.entity.Book;
import com.dexterBlaze.LMS.entity.Member;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookIssueDto {
    private LocalDate issueDate;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDate returnDate;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String status;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long bookId;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long memberId;
}
