package dev.ravi.model;

import java.util.List;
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
    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private Addresses address;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Orders> ordersList;
}
