package org.example.nominaspringboot.repository;

import org.example.nominaspringboot.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repositorio extends JpaRepository <Empleado, String> {

}
