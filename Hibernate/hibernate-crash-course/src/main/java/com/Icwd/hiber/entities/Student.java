package com.Icwd.hiber.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;          // ✅ java.util.List, NOT java.awt.List

@Entity
@Table(name="student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studentID;

    @Column(name="student_name", length=100, unique=true)
    private String name;

    @Column(name="student_college", length=200, nullable=true)
    private String college;

    private String phone;
    private String fatherName;
    private boolean active = true;

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Certificate> certificates = new ArrayList<>();  // ✅ List, not ArrayList

    @Lob
    private String about;

    // ✅ Return type List, not ArrayList
    public List<Certificate> getCertificates() {
        return certificates;
    }
    public void setCertificates(List<Certificate> certificates) {
        this.certificates = certificates;
    }

    public long getStudentID() { return studentID; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCollege() { return college; }
    public void setCollege(String college) { this.college = college; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public String getAbout() { return about; }
    public void setAbout(String about) { this.about = about; }
}