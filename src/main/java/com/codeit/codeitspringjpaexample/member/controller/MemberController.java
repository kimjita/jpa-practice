package com.codeit.codeitspringjpaexample.member.controller;

import com.codeit.codeitspringjpaexample.global.dto.PageResponseDto;
import com.codeit.codeitspringjpaexample.global.dto.SliceResponseDto;
import com.codeit.codeitspringjpaexample.member.dto.MemberDto;
import com.codeit.codeitspringjpaexample.member.entity.Member;
import com.codeit.codeitspringjpaexample.member.mapper.MemberMapper;
import com.codeit.codeitspringjpaexample.member.service.MemberService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v11/members")
@RequiredArgsConstructor
@Validated
public class MemberController {
    private final MemberService memberService;
    private final MemberMapper mapper;

    @PostMapping
    public ResponseEntity<MemberDto.Response> postMember(@RequestBody MemberDto.Post dto) {
        Member member = mapper.memberPostDtoToMember(dto);
        Member createdMember = memberService.createMember(member);
        MemberDto.Response response = mapper.memberToMemberResponseDto(createdMember);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /*@GetMapping
    public ResponseEntity getMembers(@Positive @RequestParam(defaultValue = "1") int page,
                                     @Positive @RequestParam(defaultValue = "1") int size) {
        Page<Member> pageMembers = memberService.findMembers(page - 1, size);
        List<Member> findMembers = pageMembers.getContent();
        List<MemberDto.Response> responses = mapper.membersToMemberResponseDtos(findMembers);
        PageResponseDto<MemberDto.Response> responseDto = new PageResponseDto<>(responses, pageMembers);

        return ResponseEntity.ok(responseDto);
    }*/

    @GetMapping
    public ResponseEntity getMembers(@Positive @RequestParam(defaultValue = "1") int page,
                                     @Positive @RequestParam(defaultValue = "1") int size) {
        // 서비스 계층을 통한 페이징 객체 조회(Slice)
        Slice<Member> pageMembers = memberService.findMembersToSlice(page - 1, size);
        List<Member> findMembers = pageMembers.getContent();
        List<MemberDto.Response> responses = mapper.membersToMemberResponseDtos(findMembers);
        return ResponseEntity.ok(new SliceResponseDto<>(responses, pageMembers.hasNext()));
    }

    @GetMapping("/cursor")
    public ResponseEntity getMembersByCursor(@RequestParam(defaultValue = "10") int size,
                                             @RequestParam(defaultValue = "1") int cursor) {

    }
}
