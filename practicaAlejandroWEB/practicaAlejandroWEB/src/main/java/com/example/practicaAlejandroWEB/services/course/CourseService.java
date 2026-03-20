package com.example.practicaAlejandroWEB.services.course;

import com.example.practicaAlejandroWEB.models.course.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
        private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
}
