package com.dexterBlaze.LMS.service.impl;

import com.dexterBlaze.LMS.dto.MemberDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Member;
import com.dexterBlaze.LMS.exception.MemberNotFoundException;
import com.dexterBlaze.LMS.repository.MemberRepository;
import com.dexterBlaze.LMS.service.MemberService;
import com.dexterBlaze.LMS.utils.GenericMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService {

    public final MemberRepository memberRepository;
    private final GenericMapper mapper;

    public MemberServiceImpl(MemberRepository memberRepository, GenericMapper mapper) {
        this.memberRepository = memberRepository;
        this.mapper = mapper;
    }

    public Result<Member> addMember(MemberDto memberDto) {
        Result<Member> result = isValid(memberDto);

        if (result.getCode().equals("200")) {
            Member member = Member.builder().build();
            mapper.MemberDtoToMember(memberDto, member);

            memberRepository.save(member);
            return new Result<>("201", "Member added successfully", member);
        } else {
            return result;
        }
    }

    public Result<Member> getMemberByMemberId(Long memberId) {
        Optional<Member> member = memberRepository.findById(memberId);
        if (member.isPresent()) {
            return new Result<>("200", "Member found", member.get());
        } else {
            throw new MemberNotFoundException("Member not found for ID: " + memberId);
        }
    }

    public Result<Member> updateMember(Long id, MemberDto MemberDto) {
        Result<Member> memberObj = getMemberByMemberId(id);

        if (!isMemberCodeNotUnique(MemberDto.getMemberCode())) {
            Member member = (Member) memberObj.getData();
            mapper.MemberDtoToMember(MemberDto, member);

            memberRepository.save(member);
            return new Result<>("200", "Member updated successfully");
        } else {
            return new Result<>("400", "Member code already exists");
        }
    }

    public Result<Member> deleteMemberById(Long id) {
        Result<Member> bookObj = getMemberByMemberId(id); //will throw exception if member not found

        memberRepository.deleteById(id);
        return new Result<>("200", "Member deleted successfully");
    }

    public Result<List<Member>> getAllMembers() {
        List<Member> members = memberRepository.findAll();
        if (members.isEmpty()) {
            return new Result<>("404", "No members found");
        } else {
            return new Result<>("200", "Members retrieved successfully", members);
        }
    }

    private Boolean isMemberCodeNotUnique(String memberCode) {
        return memberRepository.getMemberByMemberCode(memberCode).isPresent();
    }

    private Boolean isValidEmail(String email) {
        // Simple regex for email validation
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    private Result<Member> isValid(MemberDto memberDto) {
        if (memberDto.getName() == null || memberDto.getName().isEmpty()) {
            return new Result<>("400", "Name is required");
        } else if (!isValidEmail(memberDto.getEmail())) {
            return new Result<>("400", "Enter a valid email");
        } else if (memberDto.getPhoneNumber() < 1000000000L || memberDto.getPhoneNumber() > 9999999999L) {
            return new Result<>("400", "Invalid mobile number");
        } else if (isMemberCodeNotUnique(memberDto.getMemberCode())) {
            return new Result<>("400", "Member code already exists.");
        } else if (!memberDto.getMemberCode().matches("^[A-Z]\\d{3}$")) {
            return new Result<>("400", "Invalid member code. Eg. E001");
        } else {
            return new Result<>("200", "Member details are valid");
        }
    }
}
