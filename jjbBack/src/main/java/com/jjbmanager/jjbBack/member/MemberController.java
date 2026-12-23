package com.jjbmanager.jjbBack.member;

import com.jjbmanager.jjbBack.member.dto.MemberRequest;
import com.jjbmanager.jjbBack.member.dto.MemberResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping()
    public List<MemberResponse> getALlMember(){
        return  this.memberService.getAll();
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse createMember(@Valid @RequestBody MemberRequest memberRequest){
        return this.memberService.createMember(memberRequest);
    }


}
