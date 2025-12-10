package com.devsenior.cdiaz.university.magement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.university.magement.model.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty, Integer> {

}
