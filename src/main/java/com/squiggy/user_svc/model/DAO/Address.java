package com.squiggy.user_svc.model.DAO;

import java.util.UUID;

import jakarta.persistence.*;


@Entity
@Table(name="ADDRESSES")
public class Address {
    @Id
    UUID id;
    @Column
    String apartment;

    @Column
    String street;

    @Column
    String landmark;

    @Column
    String pinCode;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    User user;
    
}
