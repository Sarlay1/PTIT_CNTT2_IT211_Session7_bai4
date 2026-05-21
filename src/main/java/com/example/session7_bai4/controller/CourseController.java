package com.example.session7_bai4.controller;

import com.example.session7_bai4.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/{id}")
    public String getCourse(
            @PathVariable Long id
    ) {

        return courseService.getCourseById(id);
    }
}