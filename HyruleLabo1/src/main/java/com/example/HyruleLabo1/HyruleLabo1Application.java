package com.example.HyruleLabo1;

import com.example.HyruleLabo1.domain.model.Material;
import com.example.HyruleLabo1.services.MaterialServices;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class HyruleLabo1Application implements CommandLineRunner {

    @Autowired
    private MaterialServices materialServices;

	public static void main(String[] args) {
		SpringApplication.run(HyruleLabo1Application.class, args);
	}

    @Override
    public void run(String... args){
        System.out.println("----CATALOGO ORDENADO DE MAYOR A MENOR PRECIO----");
        materialServices.ordenarPrecio().forEach(System.out::println);

        System.out.println("----MATERIAL MAS CARO----");
        materialServices.materialCaro().forEach(System.out::println);

        System.out.println("----MATERIALES LEGENDARIOS----");
        materialServices.materialLegendario().forEach(System.out::println);

        System.out.println("----UBICACIONES UNICAS----");
        materialServices.ubicacionUnica().forEach(System.out::println);
    }
}
