package com.codeit.codeitspringjpaexample.member.mapper;

import com.codeit.codeitspringjpaexample.member.dto.MemberDto;
import com.codeit.codeitspringjpaexample.member.entity.Member;
import org.mapstruct.Mapper;

import java.util.List;

// dto와 Entity간 변환 역할
@Mapper(componentModel = "spring")
public interface MemberMapper {
    Member memberPostDtoToMember(MemberDto.Post dto);

    MemberDto.Response memberToMemberResponseDto(Member member);

    List<MemberDto.Response> membersToMemberResponseDtos(List<Member> member);
}
