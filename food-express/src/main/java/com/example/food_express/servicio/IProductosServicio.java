package com.example.food_express.servicio;


import java.util.List;

import com.example.food_express.modelo.entidad.Productos;



public interface IProductosServicio {
    public Productos insertarProducto(Productos producto);
    public Productos editarProducto(Long idProducto);
    public void eliminarProducto(Long idProducto);
    public List<Productos> listarProductos();
    public Productos buscarPorId(Long idProducto);
	Productos insertarProducto1(Productos producto);
}