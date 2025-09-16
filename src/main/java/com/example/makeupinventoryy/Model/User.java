package com.example.makeupinventoryy.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    // p.sh. ROLE_ADMIN, ROLE_USER
    @Column(nullable = false)
    private String role;

    @Column(nullable = false, unique = true)
    private String email;
}