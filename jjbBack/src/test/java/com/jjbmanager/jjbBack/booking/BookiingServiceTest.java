package com.jjbmanager.jjbBack.booking;

import com.jjbmanager.jjbBack.common.ConflictException;
import com.jjbmanager.jjbBack.course.Course;
import com.jjbmanager.jjbBack.course.CourseRepository;
import com.jjbmanager.jjbBack.course.CourseService;
import com.jjbmanager.jjbBack.member.Member;
import com.jjbmanager.jjbBack.member.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookiingServiceTest {
    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private CourseService courseService;

    @Mock
    private MemberService memberService;

    private Clock clock;
    private BookingService bookingService;

    @BeforeEach
    public void setUp() {
        clock = Clock.fixed(Instant.now(), ZoneId.systemDefault());
        bookingService = new BookingService(bookingRepository, courseService, memberService, clock);
    }
    //Cas où l'utilisateur réserve un cours qui a déjà débuter
    @Test
    void book_shouldThrow_whenCourseAlreadyStarted() {
        Course course = new Course();
        course.setStartsAt(LocalDateTime.now(clock).minusHours(1));


        when(courseService.findEntityById(1L)).thenReturn(course);

        assertThrows(ConflictException.class, () -> bookingService.book(1L, 1L));
    }
    //Cas où l'utilisateur réserve 2 fois
    @Test
    void book_shouldThrow_whenMemberAlreadyBooked() {
        Course course = new Course();
        course.setStartsAt(LocalDateTime.now(clock).plusHours(2));

        Member member = new Member();

        when(courseService.findEntityById(1L)).thenReturn(course);
        when(memberService.findEntityById(1L)).thenReturn(member);
        when(bookingRepository.existsByCourseAndMemberAndBookingStatus(course, member,
                BookingStatus.CONFIRMED)).thenReturn(true);

        assertThrows(ConflictException.class, () -> bookingService.book(1L, 1L));
    }

    //Cas où l'utilisateur réserve un cours déjà complet
    @Test
    void book_shouldThrow_whenCourseIsFull() {
        Course course = new Course();
        course.setStartsAt(LocalDateTime.now(clock).plusHours(2));
        course.setCapacity(1);

        Member member = new Member();

        when(courseService.findEntityById(1L)).thenReturn(course);
        when(memberService.findEntityById(1L)).thenReturn(member);
        when(bookingRepository.existsByCourseAndMemberAndBookingStatus(course, member,
                BookingStatus.CONFIRMED)).thenReturn(false);
        when(bookingRepository.countByCourseAndBookingStatus(course, BookingStatus.CONFIRMED)).thenReturn(1L);

        assertThrows(ConflictException.class, () -> bookingService.book(1L, 1L));
    }

    //Cas ou l'utilisateur souhaite annuler trop tardivement
    @Test
    void cancel_shouldThrow_whenCancellationTooLate() {
        Course course = new Course();
        course.setStartsAt(LocalDateTime.now(clock).plusMinutes(30));

        Booking booking = new Booking();
        booking.setCourse(course);
        booking.setMember(new Member());

        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));

        assertThrows(ConflictException.class, () -> bookingService.cancel(1L));
    }
}
