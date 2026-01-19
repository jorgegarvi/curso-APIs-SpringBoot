package com.georgeapp.facturacion_prod.repository;

import com.georgeapp.facturacion_prod.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

//<Entidad, tipo de la PK>
public interface ProductoRepository extends JpaRepository<Producto, Integer>{

}