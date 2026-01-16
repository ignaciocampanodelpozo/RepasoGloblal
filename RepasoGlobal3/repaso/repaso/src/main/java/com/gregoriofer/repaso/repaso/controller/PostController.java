package com.gregoriofer.repaso.repaso.controller;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gregoriofer.repaso.repaso.data.PeticionCrearUser;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/ejemplo_post")
public class PostController {

    // Caso 1
    @PostMapping("/crearUser1")
    public String crear1(@Valid @RequestBody PeticionCrearUser data) {
        return "User id: " + data.getId() + " nombre: " + data.getNombre() + " edad: " + data.getEdad();
    }

    // Caso 2
    @PostMapping(value = "/crearUser2", produces = MediaType.APPLICATION_JSON_VALUE)
    public PeticionCrearUser crear2(@Valid @RequestBody final PeticionCrearUser data) {
        return data;
    }
    
    
}
