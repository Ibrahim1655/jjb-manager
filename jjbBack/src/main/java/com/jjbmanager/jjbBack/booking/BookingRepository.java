package com.jjbmanager.jjbBack.booking;

import com.jjbmanager.jjbBack.course.Course;
import com.jjbmanager.jjbBack.member.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Long> {

    public boolean existsByCourseAndMemberAndBookingStatus(Course course, Member member, BookingStatus  status);
    public Long countByCourseAndBookingStatus(Course course, BookingStatus  status);
}
