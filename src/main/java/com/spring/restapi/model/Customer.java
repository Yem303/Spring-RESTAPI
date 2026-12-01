package com.spring.restapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true, length = 38)
    private String email;
    @Column(unique = true, length = 10)
    private String phoneNumber;
    @Column(nullable = false)
    private boolean status;

    @OneToOne(mappedBy = "customer")
    private User user;

}
