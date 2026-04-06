package com.alumni.model;

public class Student {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String course;
    private int year;

    public Student() {
    }

    public Student(Long id, String name, String email, String password, String course, int year) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.course = course;
        this.year = year;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
