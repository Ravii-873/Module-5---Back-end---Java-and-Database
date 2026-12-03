package dev.ravi.model;

import jakarta.persistence.*;

@Entity 
public class Customers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;
    private String name;
    private String lastName;
    private String cpf;
    private String phone;
    private String email;
}
