package com.ehr.ehrsystem.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patient")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // Using "id" everywhere

    //@Column(nullable = false)
    private String name;

   // @Column(nullable = false)
    private int age;

    //@Column(nullable = false)
    private String gender;

   // @Column(nullable = false)
    private String phone;

   // @Column(nullable = false)
    private String address;

    //@Column(nullable = false)
    private String treatment;

    // Auto date & time
    //@Column(nullable = false)
    private LocalDateTime visitDateTime;

    // ✅ Required by JPA
    public Patient() {
    }

    // Optional constructor
    public Patient(Long id, String name, int age, String gender, String phone,
                   String address, String treatment, LocalDateTime visitDateTime) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.treatment = treatment;
        this.visitDateTime = visitDateTime;
    }

    // 🔥 Automatically sets date before saving
    @PrePersist
    protected void onCreate() {
        this.visitDateTime = LocalDateTime.now();
    }

    // Getters & Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }

    public LocalDateTime getVisitDateTime() { return visitDateTime; }
    public void setVisitDateTime(LocalDateTime visitDateTime) { this.visitDateTime = visitDateTime; }
}
