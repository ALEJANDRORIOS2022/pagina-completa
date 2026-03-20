package com.example.practicaAlejandroWEB.models.student;

import com.example.practicaAlejandroWEB.models.course.BeanCouse;
import com.example.practicaAlejandroWEB.models.users.BeanUser;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "student")

public class BeanStudent {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstname;
    private String lastname;
    private String code;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte [] photo;

    @Enumerated(EnumType.STRING)
    private ENUM_GERDER gender;

    @OneToOne
    @JoinColumn(name = "user_id")
    private BeanUser user;

    @ManyToMany
    @JoinTable(
            joinColumns = @JoinColumn(name = "studen_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<BeanCouse> courses;

}
