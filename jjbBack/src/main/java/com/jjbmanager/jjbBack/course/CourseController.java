package com.jjbmanager.jjbBack.course;

import com.jjbmanager.jjbBack.course.dto.CourseRequest;
import com.jjbmanager.jjbBack.course.dto.CourseResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    CourseController(CourseService courseService){
        this.courseService = courseService;
    }

    @GetMapping("/{id}")
    public CourseResponse getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }

    @GetMapping
    public List<CourseResponse> getCourses(){
        return this.courseService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse saveCourse(@Valid @RequestBody CourseRequest courseRequest){
        return this.courseService.create(courseRequest);
    }

}
