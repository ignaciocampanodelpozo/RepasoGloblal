package com.gregoriofer.repaso.repaso.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gregoriofer.repaso.repaso.config.PropertiesClass;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/test")
public class TestController {

    // Atributos
    private PropertiesClass propertiesClass;

    // Constructor
    public TestController(PropertiesClass propertiesClass) {
        this.propertiesClass = propertiesClass;
    }

    @GetMapping("/prueba")
    public String prueba() {
        return "Hola " + propertiesClass.getTitulo() + " " + propertiesClass.getPie();
    }

}
