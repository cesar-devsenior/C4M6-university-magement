package com.devsenior.cdiaz.university.magement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.cdiaz.university.magement.model.entity.Course;

public interface CourseRepository extends JpaRepository<Course, String>{

}
