package com.example.food_express.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.food_express.modelo.entidad.Pagos;
import com.example.food_express.servicio.IPagosServicio;



@RestController
@RequestMapping("/api/pagos")
public class PagosControlador {

    @Autowired
    private IPagosServicio servicio;

    @GetMapping
    public List<Pagos> listarPagos() {
        return servicio.listarPagos();
    }

    @PostMapping
    public Pagos insertPago(@RequestBody Pagos pago) {
        return servicio.insertarPago(pago);
    }

    @GetMapping("/{id}")
    public Pagos editarPago(@PathVariable("id") Long idPago) {
        return servicio.editarPago(idPago);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarPago(@PathVariable("id") Long idPago) {
        try {
            servicio.eliminarPago(idPago);
            return ResponseEntity.ok("✅ Pago con ID " + idPago + " eliminado correctamente.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Error al eliminar el pago con ID " + idPago + ".");
        }
    }
}
