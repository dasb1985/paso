package com.ejemplo.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/saludar")
    public String saludar(@RequestParam(value = "nombre", defaultValue = "Mundo") String nombre) {
        return String.format("Hola, %s!", nombre);
    }

    @GetMapping("/despedirse")
    public String despedirse() {
        return "Adiós!";
    }
}
