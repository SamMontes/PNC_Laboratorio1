package com.example.HyruleLabo1.repositories;

import com.example.HyruleLabo1.domain.model.Material;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class MaterialRepository {
    private final List<Material> materiales;

    public MaterialRepository(){
        this.materiales = new ArrayList<>();

        this.materiales.add(Material.builder()
                .nombre("Bellota")
                .categoria("Comida")
                .efecto("Corazones")
                .precio(2)
                .ubicacion("Hateno Village")
                .rareza("Comun")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Diamante")
                .categoria("Mineral")
                .efecto("Ninguno")
                .precio(500)
                .ubicacion("Goron City")
                .rareza("Raro")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Escama de Farone")
                .categoria("Material")
                .efecto("Otros")
                .precio(150)
                .ubicacion("Farone")
                .rareza("Legendario")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Huevo de ave")
                .categoria("Comida")
                .efecto("Corazones")
                .precio(3)
                .ubicacion("Hateno Village")
                .rareza("Comun")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Seta de Hyrule")
                .categoria("Comida")
                .efecto("Corazones")
                .precio(2)
                .ubicacion("Great Plateau")
                .rareza("Comun")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Zafiro")
                .categoria("Mineral")
                .efecto("Ninguno")
                .precio(150)
                .ubicacion("Goron City")
                .rareza("Raro")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Corazón de Centaleón")
                .categoria("Material")
                .efecto("Ataque")
                .precio(200)
                .ubicacion("Hyrule Field")
                .rareza("Raro")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Fragmento de Estrella")
                .categoria("Material")
                .efecto("Mejora")
                .precio(300)
                .ubicacion("Great Plateau")
                .rareza("Legendario")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Escama de Eldin")
                .categoria("Material")
                .efecto("Otros")
                .precio(150)
                .ubicacion("Eldin")
                .rareza("Legendario")
                .build());

        this.materiales.add(Material.builder()
                .nombre("Núcleo ancestral gigante")
                .categoria("Material")
                .efecto("Mejora")
                .precio(200)
                .ubicacion("Hyrule Castle")
                .rareza("Legendario")
                .build());
    }

    public List<Material> getMaterials() {
        return materiales;
    }
}
