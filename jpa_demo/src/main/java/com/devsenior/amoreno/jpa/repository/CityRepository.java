package com.devsenior.amoreno.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devsenior.amoreno.jpa.model.entity.City;
import java.util.List;


@Repository
public interface CityRepository extends JpaRepository<City, String> {
    //EJEMPLOS DE LIKE: A% EMPIEZA CONA A - %A TERMINA CON A
    //%A% CONTIENE UNA A EN SU CONTENIDO 
    //% A % -> ESPACIO + A + ESPACIO
    //_A% -> EL GUIN BAJO INDICA QUE DEBE HABER UN CARACTER
    // EL IGNORECASE QUIERE DECIR QUE FUNCIONA SIN IMPORTAR SI ES MAYUSCULA O MINUSCULA
    //SELECT * FROM ciudad WHERE UPPER-LOWER(departamento) LIKE 
    List<City> findByDepartmentContainingIgnoreCase(String department);
}
