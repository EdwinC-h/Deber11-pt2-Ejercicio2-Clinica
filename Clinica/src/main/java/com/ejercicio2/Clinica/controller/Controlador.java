package com.ejercicio2.Clinica.controller;

import com.ejercicio2.Clinica.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class Controlador {
    private List<Mascota> lista = new ArrayList<>();
    public Controlador(){
        lista.add(new Mascota(201, "Max", "Perro", "2023-02-10", "Edwin Chusin"));
        lista.add(new Mascota(202, "Perico", "Perico", "2018-08-21", "Juan Carlos"));
        lista.add(new Mascota(203, "Sony", "Pez", "2025-11-17", "Carlos Lopez"));
        lista.add(new Mascota(204, "Tobi", "Perro", "2014-03-03", "Laura Torres"));
        lista.add(new Mascota(205, "Bigotes", "Gato", "2021-01-09", "Miguel Perez"));
    }

    @GetMapping("/listaMascotas")
    ResponseEntity<List> listarMascotas(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(lista);
    }

    @GetMapping ("/mascotas/{id}")
    public ResponseEntity<Mascota> obtenerLibroPorId(@PathVariable int id){
        List<Mascota> resultado = new ArrayList<>();
        for (Mascota m : lista){
            if (m.getId() == id){
                resultado.add(m);
            }
        }

        if (resultado.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body( resultado.get(0));
    }

    @GetMapping("/mascotas/menores")
    public ResponseEntity<List<Mascota>> obtenerMascotasMenores(@RequestParam int edad) {

        List<Mascota> resultado = new ArrayList<>();

        LocalDate hoy = LocalDate.now();

        for (Mascota m : lista) {

            LocalDate nacimiento = LocalDate.parse(m.getFechaNacimiento());
            int edadMascota = Period.between(nacimiento, hoy).getYears();

            if (edadMascota < edad) {
                resultado.add(m);
            }
        }

        if (resultado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type", "application/json")
                .header("Cache-Control", "no-cache")
                .header("X-App-Version", "1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(resultado);
    }

    @PostMapping("/mascotasCrear")
    public ResponseEntity<Mascota> crearMascota(@RequestBody Mascota mas){
        lista.add(mas);
        System.out.println("Mascota creada");
        System.out.println("ID: " + mas.getId());
        System.out.println("Nombre: " + mas.getNombre());
        System.out.println("Especie: " + mas.getEspecie());
        System.out.println("Fecha Nacimiento: " + mas.getFechaNacimiento());
        System.out.println("Propietario: " + mas.getPropietario());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(mas);
    }
}
