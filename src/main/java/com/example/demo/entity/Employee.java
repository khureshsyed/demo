package com.example.demo.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    // Unique identifier for each employee (primary key)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Employee's first name (cannot be null)
    @Column(name = "first_name", nullable = false)
    private String firstName;

    // Employee's last name (cannot be null)
    @Column(name = "last_name", nullable = false)
    private String lastName;

    // Employee's email address (unique and cannot be null)
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    // Default constructor (required by JPA)
    public Employee() {}

    // Parameterized constructor for easier object creation
    public Employee(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Getters and setters for encapsulation and data access
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
