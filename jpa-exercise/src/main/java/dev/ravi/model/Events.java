package dev.ravi.model;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Events {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;
    private String name;
    private String date;
    private String place;

    @OneToMany(mappedBy = "event")
    private List<Registrations> registrationsList;
}
