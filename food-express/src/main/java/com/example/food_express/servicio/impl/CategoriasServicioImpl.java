package com.example.food_express.servicio.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_express.modelo.entidad.Categorias;
import com.example.food_express.repositorio.ICategoriasRepositorio;
import com.example.food_express.servicio.ICategoriasServicio;



@Service
public class CategoriasServicioImpl implements ICategoriasServicio {

    @Autowired
    private ICategoriasRepositorio repositorio;

    @Override
    public Categorias insertarCategoria1(Categorias categoria) {
        return repositorio.save(categoria);
    }

    @Override
    public Categorias editarCategoria(Long idCategoria) {
        // Mejor manejo de errores
        return repositorio.findById(idCategoria)
                .orElseThrow(() -> new RuntimeException("❌ La categoría con ID " + idCategoria + " no existe."));
    }

    @Override
    public void eliminarCategoria(Long idCategoria) {
        Categorias categoria = repositorio.findById(idCategoria)
                .orElseThrow(() -> new RuntimeException("❌ No se puede eliminar. La categoría con ID " + idCategoria + " no existe."));
        repositorio.delete(categoria);
    }

    @Override
    public List<Categorias> listarCategorias() {
        return repositorio.findAll();
    }

    @Override
    public Categorias buscarPorId(Long idCategoria) {
        // Ahora devuelve un error claro si no existe
        return repositorio.findById(idCategoria)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró la categoría con ID " + idCategoria));
    }

	@Override
	public Categorias insertarCategoria(Categorias categoria) {
		// TODO Auto-generated method stub
		return null;
	}
}
