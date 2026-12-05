package dev.ravi.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity 
public class Enrollments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;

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
