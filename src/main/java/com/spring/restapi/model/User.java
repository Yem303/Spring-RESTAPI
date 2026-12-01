package com.spring.restapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;
@Entity
@Table(name = "users")
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class User {
        @Id
        private UUID id;
        @Column(nullable = false, unique = true, length = 28)
        private String name;
        @Column(nullable = false)
        private String password;
        @Column(nullable = false, length = 36)
        private String fullName;

        // Table connect relationship
        @OneToOne(mappedBy = "user")
        private Customer customer;

    public User(UUID uuid, String admin, String admin01, String administrator) {
        
    }
}
