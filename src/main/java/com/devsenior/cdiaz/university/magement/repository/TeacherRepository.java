package com.devsenior.cdiaz.university.magement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.devsenior.cdiaz.university.magement.model.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    // Listar los profesores que sean dirigidos por el decano con :idDocument
    List<Teacher> findByFacultyDeanIdDocument(Long idDocument);

    @Query("""
            SELECT t 
            FROM Teacher t 
            JOIN t.faculty f
            JOIN f.dean d
            WHERE d.idDocument = :deanId
            """)
    List<Teacher> getTeachersByDeanIdUsingJPQL(Long deanId);

     @Query(value = """
            SELECT t.* 
            FROM docentes t 
            JOIN facultades f on (t.numero_facultad = f.numero)
            WHERE f.cedula_decano = :deanId
            """, nativeQuery = true)
    List<Teacher> getTeachersByDeanIdUsingSQL(Long deanId);
}
