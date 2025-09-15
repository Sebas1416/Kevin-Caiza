package com.example.food_express.servicio.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_express.modelo.entidad.Productos;
import com.example.food_express.repositorio.IProductosRepositorio;
import com.example.food_express.servicio.IProductosServicio;


@Service
public class ProductosServicioImpl implements IProductosServicio {

    @Autowired
    private IProductosRepositorio repositorio;

    @Override
    public Productos insertarProducto(Productos producto) {
        return repositorio.save(producto);
    }

    @Override
    public Productos editarProducto(Long idProducto) {
        // Mejor manejo de errores
        return repositorio.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("❌ El producto con ID " + idProducto + " no existe."));
    }

    @Override
    public void eliminarProducto(Long idProducto) {
        Productos producto = repositorio.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("❌ No se puede eliminar. El producto con ID " + idProducto + " no existe."));
        repositorio.delete(producto);
    }

    @Override
    public List<Productos> listarProductos() {
        return repositorio.findAll();
    }

    @Override
    public Productos buscarPorId(Long idProducto) {
        // Ahora devuelve un error claro si no existe
        return repositorio.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró el producto con ID " + idProducto));
    }

	@Override
	public Productos insertarProducto1(Productos producto) {
		// TODO Auto-generated method stub
		return null;
	}
}