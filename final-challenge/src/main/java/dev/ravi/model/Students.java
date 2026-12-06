package dev.ravi.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import jakarta.persistence.*;

@Entity 
public class Students {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private LocalDate birthdate;

    public Students(){}
    public Students(
        String name,
        String email,
        LocalDate birthdate
    ){
        this.name = name;
        this.email = email;
        this.birthdate = birthdate;
    }
    
    public void printStudent(){
        DateTimeFormatter br = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("  ID ............: " + id);
        System.out.println("  Nome ..........: " + name);
        System.out.println("  Email .........: " + email);
        System.out.println("  Nascimento: ...: " + birthdate.format(br));
    }

    @OneToMany(mappedBy = "student")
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
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public LocalDate getBirthdate() {
        return birthdate;
    }
    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }
}
