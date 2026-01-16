package com.gregoriofer.repaso.repaso.data;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeticionModificarUser {

    // Campo id
    @NotNull(message = "El campo id no puede estar vacio")
    @Size(max = 3, message = "El campo id tiene una longitud max de 3 caracteres")
    private String id;

    // Campo nombre
    @NotNull
    @Size(max = 25, message = "El campo nombre tiene una longitud max de 25 caracteres")
    private String nombre;

    // Campo edad
    @Max(99)
    @Min(18)
    private Integer edad;

}
