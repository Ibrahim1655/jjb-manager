package com.jjbmanager.jjbBack.course.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CourseRequest(

            @NotBlank String title,
            @NotNull LocalDateTime startsAt,
            @NotNull @Min(1) Integer capacity){}

