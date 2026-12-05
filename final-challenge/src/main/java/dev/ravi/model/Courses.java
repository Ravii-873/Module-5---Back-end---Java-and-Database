package dev.ravi.model;

import java.util.List;
import jakarta.persistence.*;

@Entity 
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Integer courseHours;

    public Courses(){}
    public Courses(
        String name,
        String description,
        Integer courseHours
    ){
        this.name = name;
        this.description = description;
        this.courseHours = courseHours;
    }
    
    public void printCourse(){
        System.out.println("  ID ..............: " + id);
        System.out.println("  Nome ............:" + name);
        System.out.println("  Descrição:");
        System.out.println("    " + description);
        System.out.println("  Carga horária ...: " + courseHours);
    }

    @OneToMany(mappedBy = "course")
    private List<Enrollments> enrollmentsList;

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Integer getCourseHours() {
        return courseHours;
    }
    public void setCourseHours(Integer courseHours) {
        this.courseHours = courseHours;
    }
}
