package com.squiggy.user_svc.model.DAO;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="USERS")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID userId;

    @Column(name="name", nullable=false)
    String name;

    @Column(name="password",nullable=false)
    String password;

    @Column(name="phone", unique=true)
    String phoneNumber;

    @Column(name="email", unique=true)
    String emailId;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    List<Address> savedAdresses;
}
