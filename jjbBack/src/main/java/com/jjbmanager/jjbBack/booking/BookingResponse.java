package com.jjbmanager.jjbBack.booking;

import com.jjbmanager.jjbBack.course.Course;
import com.jjbmanager.jjbBack.member.Member;
import com.jjbmanager.jjbBack.member.dto.MemberResponse;

import java.time.LocalDateTime;

public record BookingResponse(Long id,
                              Long memberId,
                              String memberFirstName,
                              String memberLastName,
                              Long courseId,
                              String courseTitle,
                              LocalDateTime courseStartAt,
                              BookingStatus status,
                              LocalDateTime createdAt
                              ) {
}
