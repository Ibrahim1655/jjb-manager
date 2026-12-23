package com.jjbmanager.jjbBack.course;

import com.jjbmanager.jjbBack.booking.BookingRepository;
import com.jjbmanager.jjbBack.booking.BookingStatus;
import com.jjbmanager.jjbBack.common.NotFoundException;
import com.jjbmanager.jjbBack.course.dto.CourseRequest;
import com.jjbmanager.jjbBack.course.dto.CourseResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final BookingRepository bookingRepository;


    public CourseService(CourseRepository courseRepository, BookingRepository bookingRepository) {
        this.courseRepository = courseRepository;
        this.bookingRepository = bookingRepository;
    }

    public List<CourseResponse> getAll(){
        return courseRepository.findAll()
                .stream()
                .map(m -> {
                    long remaining = m.getCapacity() - bookingRepository.countByCourseAndBookingStatus(m, BookingStatus.CONFIRMED);
                    return new CourseResponse(m.getId(), m.getTitle(), m.getStartsAt(),m.getCapacity(),remaining);
                })
                .toList();
    }

    public CourseResponse create(CourseRequest request){
        Course course = new Course();
        course.setTitle(request.title());
        course.setCapacity(request.capacity());
        course.setStartsAt(request.startsAt());


        courseRepository.save(course);
        long remaining = course.getCapacity() - (long) bookingRepository.countByCourseAndBookingStatus(course,
                BookingStatus.CONFIRMED);
        return new CourseResponse(course.getId(), course.getTitle(), course.getStartsAt(),course.getCapacity(),remaining);
    }

    public CourseResponse getCourseById(Long id){
        Course course = this.courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ce cours n'existe pas"));
        long remaining = course.getCapacity() - (long) bookingRepository.countByCourseAndBookingStatus(course,
                BookingStatus.CONFIRMED);

        return new CourseResponse(course.getId(), course.getTitle(), course.getStartsAt(),course.getCapacity(),remaining);
    }

    public Course findEntityById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ce cours n'existe pas"));
    }




}
