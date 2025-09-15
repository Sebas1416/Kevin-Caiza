package com.example.food_express.servicio.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.food_express.modelo.entidad.Pagos;
import com.example.food_express.repositorio.IPagosRepositorio;
import com.example.food_express.servicio.IPagosServicio;



@Service
public class PagosServicioImpl implements IPagosServicio {

    @Autowired
    private IPagosRepositorio repositorio;

    @Override
    public Pagos insertarPago1(Pagos pago) {
        return repositorio.save(pago);
    }

    @Override
    public Pagos editarPago(Long idPago) {
        // Mejor manejo de errores
        return repositorio.findById(idPago)
                .orElseThrow(() -> new RuntimeException("❌ El pago con ID " + idPago + " no existe."));
    }

    @Override
    public void eliminarPago(Long idPago) {
        Pagos pago = repositorio.findById(idPago)
                .orElseThrow(() -> new RuntimeException("❌ No se puede eliminar. El pago con ID " + idPago + " no existe."));
        repositorio.delete(pago);
    }

    @Override
    public List<Pagos> listarPagos() {
        return repositorio.findAll();
    }

    @Override
    public Pagos buscarPorId(Long idPago) {
        // Ahora devuelve un error claro si no existe
        return repositorio.findById(idPago)
                .orElseThrow(() -> new RuntimeException("❌ No se encontró el pago con ID " + idPago));
    }

	@Override
	public Pagos insertarPago(Pagos pago) {
		// TODO Auto-generated method stub
		return null;
	}
}
