package com.dexterBlaze.LMS.service;

import com.dexterBlaze.LMS.dto.MemberDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Member;

import java.util.List;

public interface MemberService {
    Result<Member> addMember(MemberDto memberDto);
    Result<Object> getMemberByMemberId(Long memberId);
    Result<Object> updateMember(Long id, MemberDto MemberDto);
    Result<Object> deleteMemberById(Long id);
    Result<List<Member>> getAllMembers();
}
