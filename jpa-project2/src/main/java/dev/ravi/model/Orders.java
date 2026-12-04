package dev.ravi.model;

import jakarta.persistence.*;

@Entity 
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private Double value;
    private String date;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customers customer;
}
