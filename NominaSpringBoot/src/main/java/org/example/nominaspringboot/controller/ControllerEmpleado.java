package org.example.nominaspringboot.controller;

import org.example.nominaspringboot.models.Empleado;
import org.example.nominaspringboot.repository.Repositorio;
import org.example.nominaspringboot.services.ServicioEmpleado;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ControllerEmpleado {
    private final ServicioEmpleado servicioEmpleado;

    public ControllerEmpleado(ServicioEmpleado servicioEmpleado) {
        this.servicioEmpleado = servicioEmpleado;
    }

    @GetMapping("")
    public String home(Model model) {
        return "home";
    }

    @GetMapping("/empleados")
    public String empleadosList(Model model) {
        List<Empleado> listaEmpleados = servicioEmpleado.obtenerTodos();
        model.addAttribute("empleados", listaEmpleados);
        return "empleados";
    }

    @GetMapping("/verSueldo")
    public String verSueldoForm() {
        return "mostrarSueldo";
    }

    @PostMapping ("/verSueldo")
    public String verSueldo(@RequestParam String dni, Model model) {
        Empleado emp = servicioEmpleado.obtenerEmpleado(dni);
        if (emp != null) {
            model.addAttribute("empleado", emp);
        }else{
            model.addAttribute("error", "No existe el empleado");
        }
        return "mostrarSueldo";
    }

    @GetMapping("/editarEmpleado")
    public String actualizarEmpleado() {
        return "modificarEmpleado";
    }

    @PostMapping ("/editarEmpleado")
    public String actualizarEmpleado(@RequestParam String dni, Model model) {
        Empleado emp = servicioEmpleado.obtenerEmpleado(dni);
        if (emp != null) {
            model.addAttribute("empleado", emp);
        }else{
            model.addAttribute("error", "No existe el empleado");
        }
        return "modificarEmpleado";
    }

    @PostMapping ("/editarEmpleado/enviar")
    public String enviarEmpleado(Empleado emp) {
        servicioEmpleado.nuevoEmpleado(emp);
        return "home";
    }
}
