package org.example.nominaspringboot.services;

import org.example.nominaspringboot.models.Empleado;
import org.example.nominaspringboot.repository.Repositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioEmpleado {
    private final Repositorio repositorio;

    public ServicioEmpleado(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Empleado> obtenerTodos() {
        return repositorio.findAll();
    }

    public double obtenerSueldo(String id) {
        int SUELDO_BASE[] = {50000, 70000, 90000, 110000, 130000, 150000, 170000, 190000, 210000, 230000};
        Empleado emp = repositorio.findById(id).orElse(null);
        double sueldo = SUELDO_BASE[emp.getCategoria() - 1] + 5000 * emp.getAnyos();
        return sueldo;
    }

    public Empleado obtenerEmpleado(String id) {
        return repositorio.findById(id).orElse(null);
    }

    public Empleado nuevoEmpleado(Empleado empleado) {
        return repositorio.save(empleado);
    }

    public Empleado modificarEmpleadoSueldo(Empleado emp) {
        emp.setSueldo(obtenerSueldo(emp.getDni()));
        return repositorio.save(emp);
    }
}
