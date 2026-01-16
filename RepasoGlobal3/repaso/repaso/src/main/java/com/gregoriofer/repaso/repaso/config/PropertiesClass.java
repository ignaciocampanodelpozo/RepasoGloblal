package com.gregoriofer.repaso.repaso.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Configuration
@ConfigurationProperties("acceso.datos")
public class PropertiesClass {

    private String titulo;
    private String pie;
}
