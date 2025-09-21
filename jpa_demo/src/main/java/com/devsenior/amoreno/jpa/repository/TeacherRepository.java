package com.devsenior.amoreno.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.model.entity.Teacher;
import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
    List<Teacher> findAllByCityNameContaining(String city);

    List<Teacher> findAllByFirstNameAndSecondNameAndFirstLastNameAndSecondLastName(
            String firstName, String secondName, String firsLastName, String secondLastName);

    List<Teacher> findAllByFirstNameOrSecondNameOrFirstLastNameOrSecondLastName(
            String firstName, String secondName, String firsLastName, String secondLastName);

    // @Query("SELECT t FROM Teacher t WHERE t.salary >= :salary ORDER BY t.firstLastName, t.firstName") //JPQL
    @Query(value = "SELECT * FROM profesor WHERE sueldo >= :salary ORDER BY primer_apellido, primer_nombre", nativeQuery = true) //SQL
    List<Teacher> lookingBySalary(Double salary);
}
