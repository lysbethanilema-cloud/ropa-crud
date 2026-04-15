package com.example.ropacrud;

import com.example.ropacrud.model.Prenda;
import com.example.ropacrud.repository.PrendaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Optional;

@SpringBootApplication
public class RopaCrudApplication {

    public static void main(String[] args) {
        SpringApplication.run(RopaCrudApplication.class, args);
    }

    @Bean
    CommandLineRunner probarCrud(PrendaRepository repository) {
        return args -> {

            // CREAR
            Prenda p1 = new Prenda("S", "Victoria secrets", "Algodon");
            Prenda p2 = new Prenda("L", "Adidas", "Poliester");
            Prenda p3 = new Prenda("M", "Zara","Lana");
            Prenda p4 = new Prenda("XL","Nike","Algodón");
            Prenda p5 = new Prenda("L","Adidas","Poliester");

            repository.save(p1);
            repository.save(p2);
            repository.save(p3);
            repository.save(p4);
            repository.save(p5);

            System.out.println("PRENDAS GUARDADAS");
            repository.findAll().forEach(System.out::println);

            // LEER
            System.out.println("BUSCAR PRENDA CON ID 1");
            Optional<Prenda> buscada = repository.findById(1L);
            buscada.ifPresent(System.out::println);

            // ACTUALIZAR
            System.out.println("ACTUALIZAR PRENDA");
            if (buscada.isPresent()) {
                Prenda prenda = buscada.get();
                prenda.setMarca("Zara");
                repository.save(prenda);
                System.out.println("Actualizada: " + prenda);
            }

            // BORRAR
            System.out.println("ELIMINAR PRENDA CON ID 5");
            repository.deleteById(5L);

            System.out.println("LISTA FINAL EN CONSOLA");
            repository.findAll().forEach(System.out::println);
        };
    }
}