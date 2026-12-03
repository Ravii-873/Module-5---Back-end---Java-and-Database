package dev.ravi.model;

import jakarta.persistence.*;

@Entity 
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;
    private String name;
    private String description;
    private Double price;
}
