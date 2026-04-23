package com.example.HyruleLabo1.services;

import com.example.HyruleLabo1.domain.model.Material;
import com.example.HyruleLabo1.repositories.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MaterialServices {
    private final MaterialRepository materialRepository;

    public List<Material> ordenarPrecio() {
        List<Material> lista = materialRepository.getMaterials();
        return lista.stream()
                .sorted((e1, e2) -> Double.compare(e2.getPrecio(), e1.getPrecio()))
                .toList();
    }

    public List<Material> materialCaro(){
        List<Material> lista = this.ordenarPrecio();
        return lista.stream()
                .findFirst()
                .stream().toList();
    }

    public List<Material> materialLegendario(){
        List<Material> lista = materialRepository.getMaterials();
        return lista.stream()
                .filter(obj -> obj.getRareza() == "Legendario")
                .toList();
    }

    public List<String> ubicacionUnica(){
        List<Material> lista = materialRepository.getMaterials();
        return lista.stream()
                .map(Material::getUbicacion)
                .distinct()
                .collect(Collectors.toList());
    }
}
