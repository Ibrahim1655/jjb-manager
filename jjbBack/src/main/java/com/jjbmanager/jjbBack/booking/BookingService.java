package com.jjbmanager.jjbBack.booking;

import com.jjbmanager.jjbBack.common.ConflictException;
import com.jjbmanager.jjbBack.common.NotFoundException;
import com.jjbmanager.jjbBack.course.Course;
import com.jjbmanager.jjbBack.course.CourseRepository;
import com.jjbmanager.jjbBack.course.CourseService;
import com.jjbmanager.jjbBack.course.dto.CourseResponse;
import com.jjbmanager.jjbBack.member.Member;
import com.jjbmanager.jjbBack.member.MemberService;
import com.jjbmanager.jjbBack.member.dto.MemberResponse;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CourseService courseService;
    private final MemberService memberService;
    private final Clock clock;

    public BookingService(BookingRepository bookingRepository, CourseService courseService, MemberService memberService, Clock clock) {
        this.bookingRepository = bookingRepository;
        this.courseService = courseService;
        this.memberService = memberService;
        this.clock = clock;
    }


    public BookingResponse book(Long courseId, Long memberId) {
        Course course = this.courseService.findEntityById(courseId);
        if(course.getStartsAt().isBefore(LocalDateTime.now(clock))){
            throw new ConflictException("Ce cours à déjà commencé");
        }
        Member member = this.memberService.findEntityById(memberId);

        if(this.bookingRepository.existsByCourseAndMemberAndBookingStatus(course,member,BookingStatus.CONFIRMED)){
            throw new ConflictException("Vous avez déjà réservé ce cours");
        }

        long remainingSpots = course.getCapacity() - this.bookingRepository.countByCourseAndBookingStatus(course,BookingStatus.CONFIRMED);
        if(remainingSpots <= 0){
            throw new ConflictException("Ce cours est plein");
        }

        Booking booking = new Booking();
        booking.setCourse(course);
        booking.setMember(member);
        booking.setBookingStatus(BookingStatus.CONFIRMED);

        Booking saved = bookingRepository.save(booking);

        return new BookingResponse(
                saved.getId(),
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                course.getId(),
                course.getTitle(),
                course.getStartsAt(),
                saved.getBookingStatus(),
                saved.getCreatedAt()

        );
    }

    public BookingResponse cancel(Long bookingId) {
        Booking booking = this.bookingRepository.findById(bookingId).orElseThrow(()-> new NotFoundException("Vous n'avez pas réservé ce cours"));
        Course course = booking.getCourse();
        if( course.getStartsAt().isBefore(LocalDateTime.now(clock).plusHours(2))){
            throw new ConflictException("Annulation trop tardive");
        }
        Member member = booking.getMember();

        booking.setBookingStatus(BookingStatus.CANCELLED);
        Booking saved = bookingRepository.save(booking);
        return new BookingResponse(
                saved.getId(),
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                course.getId(),
                course.getTitle(),
                course.getStartsAt(),
                saved.getBookingStatus(),
                saved.getCreatedAt()
        );
    }

}
