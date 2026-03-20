package com.example.practicaAlejandroWEB.models.phone;

import com.example.practicaAlejandroWEB.models.student.BeanStudent;
import jakarta.annotation.Generated;
import jakarta.persistence.*;

@Entity
@Table(name = "phone")
public class BeanPhone {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private BeanStudent student;

}
