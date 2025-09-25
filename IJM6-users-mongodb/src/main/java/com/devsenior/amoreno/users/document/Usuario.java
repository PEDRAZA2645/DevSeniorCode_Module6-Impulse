package com.devsenior.amoreno.users.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    private String username;

    private String password;

    private String firstName;

    private String lastName;
    
}