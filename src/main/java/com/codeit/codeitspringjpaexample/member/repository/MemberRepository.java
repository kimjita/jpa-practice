package com.codeit.codeitspringjpaexample.member.repository;

import com.codeit.codeitspringjpaexample.member.entity.Member;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    public Optional<Member> findByEmail(String email);

    public Optional<Member> findByPhone(String phone);

    @Query("SELECT m FROM MEMBERS m WHERE m.name = :username")
    List<Member> findQueryByUsername(String username);

    @Query(value = "SELECT * FROM members WHERE members.name = :username",
            nativeQuery = true)
    List<Member> findNativeQueryByUsername(String username);

    Slice<Member> findAllByOrderByMemberIdDesc(Pageable pageable);

    Slice<Member> findAllByMemberIdLessThanOrderByMemberIdDesc(Integer cursor, Pageable pageable);
}
