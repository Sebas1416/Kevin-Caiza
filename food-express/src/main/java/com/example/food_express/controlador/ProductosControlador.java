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

import com.example.food_express.modelo.entidad.Productos;
import com.example.food_express.servicio.IProductosServicio;



@RestController
@RequestMapping("/api/productos")
public class ProductosControlador {

    @Autowired
    private IProductosServicio servicio;

    @GetMapping
    public List<Productos> listarProductos() {
        return servicio.listarProductos();
    }

    @PostMapping
    public Productos insertProducto(@RequestBody Productos producto) {
        return servicio.insertarProducto(producto);
    }

    @GetMapping("/{id}")
    public Productos editarProducto(@PathVariable("id") Long idProducto) {
        return servicio.editarProducto(idProducto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarProducto(@PathVariable("id") Long idProducto) {
        try {
            servicio.eliminarProducto(idProducto);
            return ResponseEntity.ok("✅ Producto con ID " + idProducto + " eliminado correctamente.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Error al eliminar el producto con ID " + idProducto + ".");
        }
    }
}
