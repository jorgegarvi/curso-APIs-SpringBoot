package com.georgeapp.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ResponseDetalleFacturaDTO {
    private Integer idProducto;
    private Integer cantidadProducto;
    private BigDecimal precioProducto;
    private BigDecimal totalFactura;
}
