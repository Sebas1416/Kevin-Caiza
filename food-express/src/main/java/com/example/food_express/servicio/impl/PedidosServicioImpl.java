package com.example.food_express.servicio.impl;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_express.modelo.entidad.Pedidos;
import com.example.food_express.repositorio.IPedidosRepositorio;
import com.example.food_express.servicio.IPedidosServicio;



@Service
public class PedidosServicioImpl implements IPedidosServicio {

    @Autowired
    private IPedidosRepositorio repositorio;

    @Override
    public Pedidos insertarPedido1(Pedidos pedido) {
        return repositorio.save(pedido);
    }

    @Override
    public Pedidos editarPedido(Long idPedido) {
        // Mejor manejo de errores
        return repositorio.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("❌ El pedido con ID " + idPedido + " no existe."));
    }

    @Override
    public void eliminarPedido(Long idPedido) {
        Pedidos pedido = repositorio.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("❌ No se puede eliminar. El pedido con ID " + idPedido + " no existe."));
        repositorio.delete(pedido);
    }

    @Override
    public List<Pedidos> listarPedidos() {
        return repositorio.findAll();
    }

    @Override
    public Pedidos buscarPorId(Long idPedido) {
        // Ahora devuelve un error claro si no existe
        return repositorio.findById(idPedido)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró el pedido con ID " + idPedido));
    }

	@Override
	public Pedidos insertarPedido(Pedidos pedido) {
		// TODO Auto-generated method stub
		return null;
	}
}
