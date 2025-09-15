package com.example.food_express.servicio.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_express.modelo.entidad.Clientes;
import com.example.food_express.repositorio.IClientesRepositorio;
import com.example.food_express.servicio.IClientesServicio;



@Service
public class ClientesServicioImpl implements IClientesServicio {

    @Autowired
    private IClientesRepositorio repositorio;

    @Override
    public Clientes insertarCliente1(Clientes cliente) {
        return repositorio.save(cliente);
    }

    @Override
    public Clientes editarCliente(Long idCliente) {
        // Mejor manejo de errores
        return repositorio.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("❌ El cliente con ID " + idCliente + " no existe."));
    }

    @Override
    public void eliminarCliente(Long idCliente) {
        Clientes cliente = repositorio.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("❌ No se puede eliminar. El cliente con ID " + idCliente + " no existe."));
        repositorio.delete(cliente);
    }

    @Override
    public List<Clientes> listarClientes() {
        return repositorio.findAll();
    }

    @Override
    public Clientes buscarPorId(Long idCliente) {
        // Ahora devuelve un error claro si no existe
        return repositorio.findById(idCliente)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró el cliente con ID " + idCliente));
    }

	@Override
	public Clientes insertarCliente(Clientes cliente) {
		// TODO Auto-generated method stub
		return null;
	}
}