package com.jjbmanager.jjbBack.common;

import com.jjbmanager.jjbBack.course.Course;
import com.jjbmanager.jjbBack.course.CourseRepository;
import com.jjbmanager.jjbBack.member.Belt;
import com.jjbmanager.jjbBack.member.Member;
import com.jjbmanager.jjbBack.member.MemberRepository;
import org.springframework.boot.ApplicationArguments;

import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements ApplicationRunner {

    private final MemberRepository memberRepository;
    private final CourseRepository courseRepository;

    public DataLoader(MemberRepository memberRepository, CourseRepository courseRepository) {
        this.memberRepository = memberRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        Member m1 = new Member();
        m1.setFirstName("Ibrahim");
        m1.setLastName("Dupont");
        m1.setEmail("ibrahim@jjb.fr");
        m1.setBelt(Belt.BLUE);
        memberRepository.save(m1);

        Course c1 = new Course();
        c1.setTitle("Gi - Débutants");
        c1.setStartsAt(LocalDateTime.now().plusDays(1));
        c1.setCapacity(10);
        courseRepository.save(c1);
    }
}
