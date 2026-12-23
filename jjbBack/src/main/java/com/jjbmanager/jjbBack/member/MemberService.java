package com.jjbmanager.jjbBack.member;

import com.jjbmanager.jjbBack.common.ConflictException;
import com.jjbmanager.jjbBack.common.NotFoundException;
import com.jjbmanager.jjbBack.member.dto.MemberRequest;
import com.jjbmanager.jjbBack.member.dto.MemberResponse;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.util.List;



@Service
public class MemberService {

    private final MemberRepository memberRepository;


    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public MemberResponse createMember(MemberRequest request){
        if (memberRepository.existsByEmail(request.email()))
            throw new ConflictException("Cet email est deja utilisé");

        Member member = new Member();
        member.setFirstName(request.firstName());
        member.setBelt(request.belt());
        member.setEmail(request.email());
        member.setLastName(request.lastName());

        Member saved = memberRepository.save(member);

        return new MemberResponse(saved.getId(), saved.getFirstName(), saved.getLastName(), saved.getEmail(), saved.getBelt());
    }
    public List<MemberResponse> getAll(){
        return memberRepository.findAll()
                .stream()
                .map(m -> new MemberResponse(m.getId(), m.getFirstName(), m.getLastName(), m.getEmail(), m.getBelt()))
                .toList();
    }

    public MemberResponse findById(Long id){
        Member member = this.memberRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Ce membre n'existe pas"));
        return new MemberResponse(member.getId(), member.getFirstName(), member.getLastName(), member.getEmail(), member.getBelt());
    }

    public Member findEntityById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ce membre n'existe pas"));
    }
}
