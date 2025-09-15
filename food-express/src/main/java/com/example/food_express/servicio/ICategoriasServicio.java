package com.example.food_express.servicio;

import java.util.List;

import com.example.food_express.modelo.entidad.Categorias;



public interface ICategoriasServicio {
    public Categorias insertarCategoria(Categorias categoria);
    public Categorias editarCategoria(Long idCategoria);
    public void eliminarCategoria(Long idCategoria);
    public List<Categorias> listarCategorias();
    public Categorias buscarPorId(Long idCategoria);
	Categorias insertarCategoria1(Categorias categoria);
}
