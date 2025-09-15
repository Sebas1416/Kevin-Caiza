package com.example.food_express.servicio;

import java.util.List;

import com.example.food_express.modelo.entidad.Clientes;



public interface IClientesServicio {
    public Clientes insertarCliente(Clientes cliente);
    public Clientes editarCliente(Long idCliente);
    public void eliminarCliente(Long idCliente);
    public List<Clientes> listarClientes();
    public Clientes buscarPorId(Long idCliente);
	Clientes insertarCliente1(Clientes cliente);
}
