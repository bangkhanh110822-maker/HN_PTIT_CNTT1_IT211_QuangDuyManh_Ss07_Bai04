package com.example.bai04.service;

import com.example.bai04.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourseById(Long id) {
        throw new ResourceNotFoundException("Khong tim thay khoa hoc, id=" + id);
    }
}
