package com.gregoriofer.repaso.repaso.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gregoriofer.repaso.repaso.data.PeticionModificarUser;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/ejemplo_put")
public class PutController {

    // Caso 1
    @PutMapping("/modificarUser1/{id}")
    public String modificar1(@PathVariable final String id, @Valid @RequestBody PeticionModificarUser data) {
        return "User modificado con id " + data.getId() + " nombre: " + data.getNombre() + " edad: " + data.getEdad();
    }

    // Caso 2
    @PutMapping(value = "/modificarUser2/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public PeticionModificarUser modificar2(@PathVariable final String id, @Valid @RequestBody final PeticionModificarUser data) {
        return data;
    }
}
