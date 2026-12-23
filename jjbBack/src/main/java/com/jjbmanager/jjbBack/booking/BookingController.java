package com.jjbmanager.jjbBack.booking;

import com.jjbmanager.jjbBack.course.CourseRepository;
import com.jjbmanager.jjbBack.member.MemberRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookingController {

    private BookingRepository bookingRepository;
    private CourseRepository courseRepository;
    private MemberRepository memberRepository;
    private BookingService bookingService;

    BookingController(BookingRepository bookingRepository, CourseRepository courseRepository, MemberRepository memberRepository, BookingService bookingService) {
        this.bookingRepository = bookingRepository;
        this.courseRepository = courseRepository;
        this.memberRepository = memberRepository;
        this.bookingService = bookingService;
    }

    @PostMapping("/courses/{id}/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse book(@PathVariable Long id, @Valid @RequestBody BookingRequest request) {
        return bookingService.book(id, request.memberId());
    }

    @PostMapping("/bookings/{id}/cancel")
    public BookingResponse cancel(@PathVariable Long id) {
        return bookingService.cancel(id);
    }
}

