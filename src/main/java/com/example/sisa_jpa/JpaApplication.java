package com.example.sisa_jpa;

import com.example.sisa_jpa.model.Article;
import com.example.sisa_jpa.model.Member;
import com.example.sisa_jpa.repository.ArticleRepository;
import com.example.sisa_jpa.repository.MemberRepository;
import jakarta.transaction.Transactional;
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
@Transactional

public class JpaApplication implements ApplicationRunner {
    private final MemberRepository memberRepository;
    private final ArticleRepository articleRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception{
//        var member1 = Member.builder()
//                .name("Lowren")
//                .email("De_Phillp11@gmail.com")
//                .age(18).build();
//        log.info("save :Lowren");
//        memberRepository.save(member1);
//        log.info("saveed {}",member1);
//
//        var member2 = Member.builder()
//                .name("Hermes")
//                .email("Castane12@gmail.com")
//                .age(18).build();
//        log.info("save :Lowren");
//        memberRepository.save(member2);
//        log.info("saveed {}",member2);
//
//        log.info("read Lowren");
//        member1 = memberRepository.findById(member1.getId()).orElseThrow();
//
//        log.info("update Lowren");
//        member1.setAge(19);
//        memberRepository.save(member1);
//        log.info("updated {}", member1);
//
//        log.info("update Hermes");
//        memberRepository.save(member2);
//        log.info("updated {}", member2);
//
//        log.info("애플리케이션 종료");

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

//        Example<Member> example = Example.of(
//                Member.builder().name("Lowren").age(18).build(),
//                ExampleMatcher.matchingAll());
//        List<Member> members2 = memberRepository.findAll(example);
//        for (Member m3: members2){
//            log.info("{}",m3.getName());
//        }
//
//        List<Object[]> memberStatsList = memberRepository.getMemberStatsNativeObjects();
//        for (Object[] ob : memberStatsList) {
//            String name = (String) ob[0];
//            String email = (String) ob[1];
//            Long count = (Long) ob[2];
//            log.info("{} {} {}", name, email, count);
//        }
        var member = Member.builder()
                .name("윤서준")
                .email("SeojunYoon@hanbit.co.kr")
                .age(10).build();
        memberRepository.save(member);

        var article = Article.builder()
                .title("방학 첫날이다.")
                .description("오늘은 열심히 방학 숙제를 했다")
                .member(member).build();
        articleRepository.save(article);

        var articles = articleRepository.findAll();
        for (Article particle : articles) {
            log.info("{}", particle);
        }
    }
}
