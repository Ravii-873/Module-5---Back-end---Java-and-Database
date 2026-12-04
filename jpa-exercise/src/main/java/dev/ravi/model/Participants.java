package dev.ravi.model;

import java.util.List;
import jakarta.persistence.*;

@Entity 
public class Participants {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long participantId;
    private String name;
    private String email;

    @OneToMany(mappedBy = "participant")
    private List<Registrations> registrationsList;
}
