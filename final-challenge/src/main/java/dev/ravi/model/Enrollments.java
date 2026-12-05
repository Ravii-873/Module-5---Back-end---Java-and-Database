package dev.ravi.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity 
public class Enrollments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;

    public Enrollments(){}
    public Enrollments(
        Students student,
        Courses course
    ){
        this.student = student;
        this.course = course;
        this.date = LocalDate.now();
    }
    
    @ManyToOne
    private Students student;

    @ManyToOne
    private Courses course;

    public Long getId() {
        return id;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
