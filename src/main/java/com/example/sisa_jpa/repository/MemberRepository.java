package com.example.sisa_jpa.repository;

import com.example.sisa_jpa.model.Member;
import org.hibernate.annotations.ListIndexBase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface MemberRepository extends JpaRepository<Member, Long> {
    //이름으로 조회
    List<Member> findAllByName(String name);
    List<Member> findByName(String name);
    List<Member> findByNameIs(String name);
    List<Member> findByNameEquals(String name);

    List<Member> getByName(String name);
    List<Member> queryByName(String name);
    List<Member> readByName(String name);
    List<Member> searchByName(String name);
}
