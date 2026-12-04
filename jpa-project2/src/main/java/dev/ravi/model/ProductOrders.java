package dev.ravi.model;

import jakarta.persistence.*;

@Entity
public class ProductOrders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productOrderId;

    @ManyToOne
    private Orders order;

    @ManyToOne
    private Products product;
}
