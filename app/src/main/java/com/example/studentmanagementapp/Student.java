package com.example.studentmanagementapp;

public class Student {
    private String id;
    private String name;
    private String rollNumber;
    private String department;
    private String email;

    public Student() {
        // Required empty constructor for Firebase
    }

    public Student(String id, String name, String rollNumber, String department, String email) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.department = department;
        this.email = email;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}