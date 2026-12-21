package com.example.sisa_jpa;

import com.example.sisa_jpa.model.Member;
import com.example.sisa_jpa.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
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

//        List<Member> m = memberRepository.findAllByName("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//        List<Member> m1 = memberRepository.findByName("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//        List<Member> m2 = memberRepository.findByNameIs("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//        List<Member> m3 = memberRepository.findByNameEquals("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//
//        List<Member> m4 = memberRepository.getByName("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//        List<Member> m5 = memberRepository.queryByName("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//        List<Member> m6 = memberRepository.readByName("Lowren");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }
//        List<Member> m7 = memberRepository.searchByName("Rahti");
//        for (int i=0;i<m.size();i++){
//            log.info(m.get(i).getName());
//        }

        Example<Member> example = Example.of(
                Member.builder().name("Lowren").age(18).build(),
                ExampleMatcher.matchingAll());
        List<Member> members2 = memberRepository.findAll(example);
        for (Member m3: members2){
            log.info("{}",m3.getName());
        }

        List<Object[]> memberStatsList = memberRepository.getMemberStatsObject();
        for (Object[] ob : memberStatsList) {
            String name = (String) ob[0];
            String email = (String) ob[1];
            Long count = (Long) ob[2];
            log.info("{} {} {}", name, email, count);
        }
    }
}
