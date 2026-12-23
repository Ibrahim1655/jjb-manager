package com.jjbmanager.jjbBack.course.dto;

import java.time.LocalDateTime;

public record CourseResponse(Long id, String title, LocalDateTime startsAt, Integer capacity,Long remainingSpot) {

}
