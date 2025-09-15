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

import com.example.food_express.modelo.entidad.Pedidos;
import com.example.food_express.servicio.IPedidosServicio;



@RestController
@RequestMapping("/api/pedidos")
public class PedidosControlador {

    @Autowired
    private IPedidosServicio servicio;

    @GetMapping
    public List<Pedidos> listarPedidos() {
        return servicio.listarPedidos();
    }

    @PostMapping
    public Pedidos insertPedido(@RequestBody Pedidos pedido) {
        return servicio.insertarPedido(pedido);
    }

    @GetMapping("/{id}")
    public Pedidos editarPedido(@PathVariable("id") Long idPedido) {
        return servicio.editarPedido(idPedido);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarPedido(@PathVariable("id") Long idPedido) {
        try {
            servicio.eliminarPedido(idPedido);
            return ResponseEntity.ok("✅ Pedido con ID " + idPedido + " eliminado correctamente.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Error al eliminar el pedido con ID " + idPedido + ".");
        }
    }
}
