package dev.ravi.model;

import jakarta.persistence.*;

@Entity 
public class Addresses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    private String country;
    private String state;
    private String zipCode;
    private String city;
    private Integer number;
    private String complement;
    private String addressLine;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customers customer;
}
