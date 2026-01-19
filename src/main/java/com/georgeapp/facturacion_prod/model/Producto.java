package com.georgeapp.facturacion_prod.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="productos")
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idProducto;
    private String nombreProducto;
    private String detalleProducto;
    private BigDecimal precioProducto;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime fechaCreadoProducto;
    @UpdateTimestamp
    private LocalDateTime fechaActualizadoProducto;
}
