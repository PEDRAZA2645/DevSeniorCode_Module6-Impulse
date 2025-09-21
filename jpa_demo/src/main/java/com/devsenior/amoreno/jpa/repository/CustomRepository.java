package com.devsenior.amoreno.jpa.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.devsenior.amoreno.jpa.model.dto.TeacherResponse;
import com.devsenior.amoreno.jpa.model.entity.Teacher;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.Predicate;

@Repository
public class CustomRepository {

    private final EntityManager entityManager;

    public CustomRepository(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
    
    public List<Teacher> findTeachersByName(String name1, String name2, String lastName1, String lastName2) {
        var criteriaBuilder = entityManager.getCriteriaBuilder();
        var criteriaQuery = criteriaBuilder.createQuery(Teacher.class);
        var data = criteriaQuery.from(Teacher.class);
        var conditions = new ArrayList<Predicate>();
        if(name1 != null) conditions.add(criteriaBuilder.equal(data.get("firstName"), name1));
        if(name2 != null) conditions.add(criteriaBuilder.equal(data.get("secondName"), name2));
        if(lastName1 != null) conditions.add(criteriaBuilder.equal(data.get("firstLastName"), lastName1));
        if(lastName2 != null) conditions.add(criteriaBuilder.equal(data.get("secondLastName"), lastName2));
        criteriaQuery.where(criteriaBuilder.and(conditions.toArray(new Predicate[0])));
        return entityManager.createQuery(criteriaQuery).getResultList();
    }
}
