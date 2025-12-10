package com.devsenior.cdiaz.university.magement.model.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "facultades")
public class Faculty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "numero")
    private Integer number;

    @Column(name = "nombre", nullable = false, length = 100)
    private String name;

    @Column(name = "ubicacion", length = 250)
    private String location;

    @OneToMany(mappedBy = "faculty")
    private List<Teacher> teachers;

    @OneToOne
    @JoinColumn(name = "cedula_decano")
    private Dean dean;

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setTeachers(List<Teacher> teachers) {
        this.teachers = teachers;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public void setDean(Dean dean) {
        this.dean = dean;
    }

    public Dean getDean() {
        return dean;
    }

}
