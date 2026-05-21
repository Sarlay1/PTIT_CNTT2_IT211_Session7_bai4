package com.example.session7_bai4.service;

import com.example.session7_bai4.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourseById(Long id) {

        throw new ResourceNotFoundException(
                "Không tìm thấy khóa học với id = " + id
        );
    }
}