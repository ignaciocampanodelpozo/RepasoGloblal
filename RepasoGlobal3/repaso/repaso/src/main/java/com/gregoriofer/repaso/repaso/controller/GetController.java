package com.gregoriofer.repaso.repaso.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/ejemplo_get")
public class GetController {

    // Caso1
    @GetMapping("/buscarUser1")
    public String buscar1(
        @RequestParam (name = "id", required = true) final String id,
        @RequestParam (name = "nombre", required = true) final String nombre,
        @RequestParam (name = "edad", required = false) final Integer edad) {
        return "User id: " + id + " nombre: " + nombre + " edad: " + edad;
    }

    // Caso 2
    @GetMapping("/buscarUser2/{id}/{nombre}/{edad}")
    public String buscar2(@PathVariable final String id, @PathVariable final String nombre, @PathVariable final Integer edad) {
        return "User id: " + id + " nombre: " + nombre + " edad: " + edad;
    }
}
