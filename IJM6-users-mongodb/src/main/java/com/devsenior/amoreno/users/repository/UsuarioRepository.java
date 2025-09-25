package com.devsenior.amoreno.users.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.devsenior.amoreno.users.document.Usuario;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    
}
