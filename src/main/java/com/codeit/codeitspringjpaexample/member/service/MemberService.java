package com.codeit.codeitspringjpaexample.member.service;

import com.codeit.codeitspringjpaexample.member.entity.Member;
import com.codeit.codeitspringjpaexample.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;

    public Member createMember(Member member) {
        // 중복 멤버 거르기
        verifyExistsEmail(member.getEmail());
        verifyExistsPhone(member.getPhone());
        return memberRepository.save(member);
    }

    private void verifyExistsEmail(String email) {
        Optional<Member> findMember = memberRepository.findByEmail(email);
        if (findMember.isPresent()) {
            throw new RuntimeException("Email already exists");
        }
    }

    private void verifyExistsPhone(String phone) {
        Optional<Member> findMember = memberRepository.findByPhone(phone);
        if (findMember.isPresent()) {
            throw new RuntimeException("Phone already exists");
        }
    }

    public Page<Member> findMembers(int page, int size) {
        return memberRepository.findAll(PageRequest.of(page, size, Sort.by("memberId").descending()));
    }

    public Slice<Member> findMembersToSlice(int page, int size) {
        return memberRepository.findAllByOrderByMemberIdDesc(PageRequest.of(page, size,
                Sort.by("memberId").descending()));
    }

    public Slice<Member> findMembersByCursor(Integer cursor, int size) {
        PageRequest pageable = PageRequest.of(0, size, Sort.by("memberId").descending());

        if (cursor == null) {
            return memberRepository.findAllByOrderByMemberIdDesc(pageable);
        } else {
            return memberRepository.findAllByMemberIdLessThanOrderByMemberIdDesc(cursor, pageable);
        }
    }

}
