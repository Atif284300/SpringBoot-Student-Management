package com.practice.practice.Identity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Entity
@Table(name = "new_students")
@Data
@NoArgsConstructor
public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @NonNull
    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "Passwords")
    private String password;

    @Column(name="Role")
    private String role;

    @Column(name="Standard")
    private int standard;

    @Column(name= "phone_number")
    private long phoneNumber;
}
