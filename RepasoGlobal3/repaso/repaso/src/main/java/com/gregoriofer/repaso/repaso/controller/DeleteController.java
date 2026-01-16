package com.gregoriofer.repaso.repaso.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ejemplo_delete")
public class DeleteController {

    @DeleteMapping("/eliminarUser/{id}")
    public String eliminar(@PathVariable final String id){
        return "User con id: " + id + " eliminado";
    }
}
