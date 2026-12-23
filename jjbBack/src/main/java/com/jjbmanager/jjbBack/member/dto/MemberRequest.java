package com.jjbmanager.jjbBack.member.dto;

import com.jjbmanager.jjbBack.member.Belt;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MemberRequest(
        @NotBlank String  firstName,
        @NotBlank String  lastName,
        @NotBlank @Email String email,
        @NotNull Belt belt){}




