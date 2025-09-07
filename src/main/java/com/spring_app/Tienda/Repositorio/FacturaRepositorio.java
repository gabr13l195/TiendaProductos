package com.spring_app.Tienda.Repositorio;

import com.spring_app.Tienda.Entidad.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacturaRepositorio extends JpaRepository<Factura, Long> {
    List<Factura>findByNumeroFactura(Long numeroFactura);
}
