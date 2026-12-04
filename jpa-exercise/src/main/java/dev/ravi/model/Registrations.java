package dev.ravi.model;

import jakarta.persistence.*;

@Entity
public class Registrations {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long registrationId;
    private String date;
    private Boolean isConfirmed;

    @ManyToOne
    private Events event;

    @ManyToOne
    private Participants participant;
}
