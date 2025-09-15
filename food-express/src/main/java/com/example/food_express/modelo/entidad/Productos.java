package com.example.food_express.modelo.entidad;


import java.io.Serializable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data

public class Productos implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProducto;
    
    private String nombreProducto;
    private String descripcionProducto;
    private double precioProducto;
    
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "fkIdCategoria")
    private Categorias categoria;

    // 🔥 Nueva relación con Pedidos
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fkIdPedido")
    private Pedidos pedido;
}
