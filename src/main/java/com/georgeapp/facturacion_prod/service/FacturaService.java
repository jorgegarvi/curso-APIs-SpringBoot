package com.georgeapp.facturacion_prod.service;

import com.georgeapp.facturacion_prod.dto.RequestDetalleFacturaDTO;
import com.georgeapp.facturacion_prod.dto.RequestFacturaDTO;
import com.georgeapp.facturacion_prod.dto.ResponseFacturaDTO;
import com.georgeapp.facturacion_prod.model.DetalleFactura;
import com.georgeapp.facturacion_prod.model.Factura;
import com.georgeapp.facturacion_prod.model.Producto;
import com.georgeapp.facturacion_prod.repository.FacturaRepository;
import com.georgeapp.facturacion_prod.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FacturaService {
    private final FacturaRepository facturaRepository;
    private final ProductoRepository productoRepository;
    private final ModelMapper modelMapper;

    public FacturaService(FacturaRepository facturaRepository, ProductoRepository productoRepository, ModelMapper modelMapper) {
        this.facturaRepository = facturaRepository;
        this.productoRepository = productoRepository;
        this.modelMapper = modelMapper;
    }

    //Obtener todas las facturas, por cada factura se mapea a Objeto ResponseFacturaDTO y luego se convierte en List
    public List<ResponseFacturaDTO> findAll(){
        return facturaRepository.findAll().stream().map(
                factura -> modelMapper.map(factura, ResponseFacturaDTO.class)
        ).collect(Collectors.toList());
    }

    public Optional<ResponseFacturaDTO> findById(Integer id){
        return facturaRepository.findById(id).map(
                factura -> modelMapper.map(factura, ResponseFacturaDTO.class)
        );
    }

    //Eliminar facturas por su id
    public void deleteById(Integer id){
        facturaRepository.deleteById(id);
    }

    //Se debe guardar en las dos tablas (si hay un error y solo se inserta en una hace rollback)
    @Transactional
    public ResponseFacturaDTO save(RequestFacturaDTO requestFacturaDTO){
        Factura factura = new Factura();
        BigDecimal subtotalFactura = BigDecimal.ZERO;
        Set<DetalleFactura> detalles = new HashSet<>();

        factura.setNumeroFactura(requestFacturaDTO.getNumeroFactura());

        for(RequestDetalleFacturaDTO detalleFacturaDTO: requestFacturaDTO.getDetalleFactura()){
            //Producto producto = productoRepository.findById(detalleFacturaDTO.getIdProducto()).get();
            Producto producto = productoRepository.findById(detalleFacturaDTO.getIdProducto()).orElseThrow(
                    ()->new RuntimeException("Producto no encontrado")
            );

            BigDecimal totalProducto = producto.getPrecioProducto().multiply(BigDecimal.valueOf(detalleFacturaDTO.getCantidadProducto()));
            subtotalFactura = subtotalFactura.add(totalProducto);

            DetalleFactura detalleFactura = new DetalleFactura();
            detalleFactura.setIdProducto(detalleFacturaDTO.getIdProducto());
            detalleFactura.setPrecioProducto(producto.getPrecioProducto());
            detalleFactura.setCantidadProducto(detalleFacturaDTO.getCantidadProducto());
            detalleFactura.setTotalFactura(totalProducto);
            detalleFactura.setFactura(factura);

            detalles.add(detalleFactura);
        }
        factura.setDetalleFactura(detalles);
        factura.setSubtotalFactura(subtotalFactura);
        factura.setTotalFactura(subtotalFactura.add(subtotalFactura.multiply(BigDecimal.valueOf(factura.getIVA()))));

        Factura savedFactura = facturaRepository.save(factura);

        return modelMapper.map(savedFactura, ResponseFacturaDTO.class);
    }
}
