package com.georgeapp.facturacion_prod.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ResponseFacturaDTO {
    private Integer idFactura;
    private String numeroFactura;
    private BigDecimal subtotalFactura;
    private BigDecimal totalFactura;
    private LocalDateTime fechaCreadoFactura;
    private Set<ResponseDetalleFacturaDTO> detalleFactura;
}
