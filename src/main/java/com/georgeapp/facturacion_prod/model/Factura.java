package com.georgeapp.facturacion_prod.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "facturas")
@Getter
@Setter
public class Factura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFactura;
    private String numeroFactura;
    private BigDecimal subtotalFactura;
    private BigDecimal totalFactura;

    //No mapea como columna
    @Transient
    private final double IVA = 0.21; //21%

    @CreationTimestamp
    private LocalDateTime fechaCreadoFactura;

    //Relación uno a muchos para el atributo detalleFactura
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "factura", orphanRemoval = true)
    private Set<DetalleFactura> detalleFactura;
}
