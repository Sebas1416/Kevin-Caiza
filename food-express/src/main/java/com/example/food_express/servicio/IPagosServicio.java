package com.example.food_express.servicio;

import java.util.List;

import com.example.food_express.modelo.entidad.Pagos;



public interface IPagosServicio {
    public Pagos insertarPago(Pagos pago);
    public Pagos editarPago(Long idPago);
    public void eliminarPago(Long idPago);
    public List<Pagos> listarPagos();
    public Pagos buscarPorId(Long idPago);
	Pagos insertarPago1(Pagos pago);
}
