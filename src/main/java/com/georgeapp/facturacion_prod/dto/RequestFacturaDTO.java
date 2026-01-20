package com.georgeapp.facturacion_prod.dto;

import lombok.Data;
import java.util.Set;

@Data
public class RequestFacturaDTO {
    private Integer idFactura;
    private String numeroFactura;
    private Set<RequestDetalleFacturaDTO> detalleFactura;
}
