package com.alumni.model;

public class Alumni {
    private Long id;
    private String name;
    private String course;
    private int passingYear;
    private String email;

    public Alumni() {
    }

    public Alumni(Long id, String name, String course, int passingYear, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.passingYear = passingYear;
        this.email = email;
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

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getPassingYear() {
        return passingYear;
    }

    public void setPassingYear(int passingYear) {
        this.passingYear = passingYear;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
