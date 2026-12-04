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

    public Participants(){}
    public Participants(
        String name,
        String email
    ){
        this.name = name;
        this.email = email;
    }

    public Long getParticipantId() {
        return participantId;
    }

    public void setParticipantId(Long participantId) {
        this.participantId = participantId;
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

    public List<Registrations> getRegistrationsList() {
        return registrationsList;
    }

    public void setRegistrationsList(List<Registrations> registrationsList) {
        this.registrationsList = registrationsList;
    }
}
