package com.dexterBlaze.LMS.controller;

import com.dexterBlaze.LMS.dto.MemberDto;
import com.dexterBlaze.LMS.dto.Result;
import com.dexterBlaze.LMS.entity.Member;
import com.dexterBlaze.LMS.service.impl.MemberServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/member")
public class MemberController {
    public final MemberServiceImpl memberService;

    public MemberController(MemberServiceImpl memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/add")
    public Result<Member> addMember(@RequestBody MemberDto memberDto) {
        return memberService.addMember(memberDto);
    }

    @GetMapping("/id/{id}")
    public Result<Object> getMemberByMemberId(@PathVariable Long id) {
        return memberService.getMemberByMemberId(id);
    }

    @PutMapping("id/{id}")
    public Result<Object> updateMember(@PathVariable Long id, @RequestBody MemberDto memberDto) {
        return memberService.updateMember(id, memberDto);
    }

    @DeleteMapping("id/{id}")
    public Result<Object> deleteMemberById(@PathVariable Long id) {
        return memberService.deleteMemberById(id);
    }

    @GetMapping("/all")
    public Result<List<Member>> getAllMembers() {
        return memberService.getAllMembers();
    }
}