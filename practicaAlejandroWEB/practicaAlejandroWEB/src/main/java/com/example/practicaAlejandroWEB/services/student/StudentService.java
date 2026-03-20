package com.example.practicaAlejandroWEB.services.student;

import com.example.practicaAlejandroWEB.models.student.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

}
