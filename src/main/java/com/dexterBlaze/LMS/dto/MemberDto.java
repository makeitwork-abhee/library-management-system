package com.dexterBlaze.LMS.dto;

import com.dexterBlaze.LMS.entity.BookIssue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MemberDto {
    private String name;

    private String email;

    private Long phoneNumber;

    private String memberCode;
}

