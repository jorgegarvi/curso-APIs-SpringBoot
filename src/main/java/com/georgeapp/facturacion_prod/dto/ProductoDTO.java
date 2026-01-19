package com.georgeapp.facturacion_prod.dto;

import com.georgeapp.facturacion_prod.model.Producto;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductoDTO {
    private int idProducto;
    private String nombreProducto;
    private String detalleProducto;
    private BigDecimal precioProducto;

}
