package org.example.nominaspringboot.controller;

import org.example.nominaspringboot.models.Empleado;
import org.example.nominaspringboot.repository.Repositorio;
import org.example.nominaspringboot.services.ServicioEmpleado;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RestControllerEmpleado {
    private final ServicioEmpleado servicioEmpleado;

    public RestControllerEmpleado(ServicioEmpleado servicioEmpleado) {
        this.servicioEmpleado = servicioEmpleado;
    }

    @GetMapping("/empleados")
    public List<Empleado> empleadosList() {
        return servicioEmpleado.obtenerTodos();
    }

    @GetMapping("/empleados/{dni}")
    public Empleado verEmpledo(@PathVariable  String dni) {
        return servicioEmpleado.obtenerEmpleado(dni);
    }

    @GetMapping("/empleados/sueldo/{dni}")
    public double verSueldo(@PathVariable  String dni) {
        return servicioEmpleado.obtenerEmpleado(dni).getSueldo();
    }

}
