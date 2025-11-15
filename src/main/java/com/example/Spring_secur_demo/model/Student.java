package com.example.Spring_secur_demo.model;

/* import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor */
public class Student {
    private int id;
    private String name;
    private String tech;

    // No-arg constructor (needed for Jackson)
    public Student() {}

    // All-args constructor
    public Student(int id, String name, String tech) {
        this.id = id;
        this.name = name;
        this.tech = tech;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTech() { return tech; }
    public void setTech(String tech) { this.tech = tech; }
}
