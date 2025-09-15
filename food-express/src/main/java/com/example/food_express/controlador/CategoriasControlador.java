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

import com.example.food_express.modelo.entidad.Categorias;
import com.example.food_express.servicio.ICategoriasServicio;



@RestController
@RequestMapping("/api/categorias")
public class CategoriasControlador {

    @Autowired
    private ICategoriasServicio servicio;

    @GetMapping
    public List<Categorias> listarCategorias() {
        return servicio.listarCategorias();
    }

    @PostMapping
    public Categorias insertCategoria(@RequestBody Categorias categoria) {
        return servicio.insertarCategoria(categoria);
    }

    @GetMapping("/{id}")
    public Categorias editarCategoria(@PathVariable("id") Long idCategoria) {
        return servicio.editarCategoria(idCategoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarCategoria(@PathVariable("id") Long idCategoria) {
        try {
            servicio.eliminarCategoria(idCategoria);
            return ResponseEntity.ok("✅ Categoría con ID " + idCategoria + " eliminada correctamente.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Error al eliminar la categoría con ID " + idCategoria + ".");
        }
    }
}
