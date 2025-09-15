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

import com.example.food_express.modelo.entidad.Clientes;
import com.example.food_express.servicio.IClientesServicio;



@RestController
@RequestMapping("/api/clientes")
public class ClientesControlador {

    @Autowired
    private IClientesServicio servicio;

    @GetMapping
    public List<Clientes> listarClientes() {
        return servicio.listarClientes();
    }

    @PostMapping
    public Clientes insertCliente(@RequestBody Clientes cliente) {
        return servicio.insertarCliente(cliente);
    }

    @GetMapping("/{id}")
    public Clientes editarCliente(@PathVariable("id") Long idCliente) {
        return servicio.editarCliente(idCliente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCliente(@PathVariable("id") Long idCliente) {
        try {
            servicio.eliminarCliente(idCliente);
            return ResponseEntity.ok("✅ Cliente con ID " + idCliente + " eliminado correctamente.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Error al eliminar el cliente con ID " + idCliente + ".");
        }
    }
}
