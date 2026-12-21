package com.example.sisa_jpa.repository;

import com.example.sisa_jpa.model.Member;
import jakarta.transaction.Transactional;
import org.hibernate.annotations.ListIndexBase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.beans.Transient;
import java.util.List;

@Repository

public interface MemberRepository extends JpaRepository<Member, Long> {

    @Modifying
    @Query("UPDATE Member m set m.age = :age")
    @Transactional
    int setMemberAge(Integer age);

    @Query(value = """
        SELECT m.name, m.email, COUNT(a.id) as count
        FROM Member m LEFT JOIN Article a ON m.id = a.member_id
        GROUP BY m.id, m.email, m.name ORDER BY count desc 
    """, nativeQuery = true)
    List<Object[]> getMemberStatsNativeObjects();

    ScopedValue<Object> findAllById(Long id);

    //이름으로 조회
//    List<Member> findAllByName(String name);
//    List<Member> findByName(String name);
//    List<Member> findByNameIs(String name);
//    List<Member> findByNameEquals(String name);
//
//    List<Member> getByName(String name);
//    List<Member> queryByName(String name);
//    List<Member> readByName(String name);
//    List<Member> searchByName(String name);
}
