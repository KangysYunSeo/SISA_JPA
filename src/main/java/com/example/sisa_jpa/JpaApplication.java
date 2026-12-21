package com.example.sisa_jpa;

import com.example.sisa_jpa.model.Member;
import com.example.sisa_jpa.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor

public class JpaApplication implements ApplicationRunner {
    private final MemberRepository memberRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception{
        memberRepository.save(Member.builder()
                .name("Lowren")
                .email("De_Phillp11@gmail.com")
                .age(18).build());
        memberRepository.save(Member.builder()
                .name("Hermes")
                .email("Castane12@gmail.com")
                .age(18).build());

        List<Member> m = memberRepository.findAllByName("Lowren");
        for (int i=0;i<m.size();i++){
            log.info(m.get(i).getName());
        }
    }
}
