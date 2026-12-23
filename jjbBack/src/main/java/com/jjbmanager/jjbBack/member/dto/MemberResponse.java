package com.jjbmanager.jjbBack.member.dto;

import com.jjbmanager.jjbBack.member.Belt;

public record MemberResponse(Long id, String firstName, String lastName, String email, Belt belt) {
}
