package com.example.food_express.repositorio;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.example.food_express.modelo.entidad.Productos;



@Repository
@Component
public interface IProductosRepositorio extends JpaRepository<Productos, Long> {
}