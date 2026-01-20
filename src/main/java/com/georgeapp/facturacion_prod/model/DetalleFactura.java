package com.georgeapp.facturacion_prod.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "detalles")
@Getter
@Setter
public class DetalleFactura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDetalleFactura;
    private Integer idProducto;
    private Integer cantidadProducto;
    private BigDecimal precioProducto;
    private BigDecimal totalFactura;

    @CreationTimestamp
    private LocalDateTime fechaCreadoDetalleFactura;

    //Relación con la tabla Factura (FK)
    @ManyToOne
    @JsonIgnore
    private Factura factura;
}