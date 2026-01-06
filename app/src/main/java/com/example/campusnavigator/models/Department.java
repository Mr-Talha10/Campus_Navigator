package com.example.campusnavigator.models;

public class Department {
    private String name;
    private String faculty;
    private String description;

    public Department(String name, String faculty, String description) {
        this.name = name;
        this.faculty = faculty;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDescription() {
        return description;
    }
}
