package com.example.food_express.servicio;

import java.util.List;

import com.example.food_express.modelo.entidad.Pedidos;



public interface IPedidosServicio {
    public Pedidos insertarPedido(Pedidos pedido);
    public Pedidos editarPedido(Long idPedido);
    public void eliminarPedido(Long idPedido);
    public List<Pedidos> listarPedidos();
    public Pedidos buscarPorId(Long idPedido);
	Pedidos insertarPedido1(Pedidos pedido);
}