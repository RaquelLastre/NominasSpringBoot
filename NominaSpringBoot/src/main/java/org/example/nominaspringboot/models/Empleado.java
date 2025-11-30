package org.example.nominaspringboot.models;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Empleado {
    @Id
    private String dni;
    private String nombre;
    private char sexo;
    private int categoria;
    private int anyos;
    private double sueldo;
}