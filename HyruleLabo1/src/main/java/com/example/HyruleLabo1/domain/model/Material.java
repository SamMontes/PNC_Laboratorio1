package com.example.HyruleLabo1.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Material {
    private String nombre;
    private String categoria;
    private String efecto;
    private int precio;
    private String ubicacion;
    private String rareza;

    @Override
    public String toString() {
        return "[HYRULE-DB] Nombre: " + nombre +
                " | Categoria: " + categoria +
                " | Precio: " + precio;
    }
}
