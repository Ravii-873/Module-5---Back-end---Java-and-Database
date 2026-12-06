package dev.ravi.model;

import java.time.LocalDate;
import java.time.Period;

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
    
    public void printEnrollment(){
        System.out.println("  ID da matrícula: " + id);
        System.out.println("  Aluno:");
        System.out.println("    ID: " + student.getId());
        System.out.println("    Nome: " + student.getName());
        System.out.println("    Idade: " + Period.between(student.getBirthdate(), LocalDate.now()).getYears() + " anos");
        System.out.println("  Curso:");
        System.out.println("    ID: " + course.getId());
        System.out.println("    Nome: " + course.getName());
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
    public Students getStudent() {
        return student;
    }
    public Courses getCourse() {
        return course;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}
