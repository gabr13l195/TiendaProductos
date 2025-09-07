package com.spring_app.Tienda.Servicio;

import com.spring_app.Tienda.Entidad.Factura;
import com.spring_app.Tienda.Entidad.Producto;
import com.spring_app.Tienda.Repositorio.FacturaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacturaServicio {
    @Autowired
    private FacturaRepositorio facturaRepositorio;

    public List<Producto> buscarProductoByFactura(Long numeroFactura){
        return facturaRepositorio.findByNumeroFactura(numeroFactura).stream()
                .map(Factura::getProducto)
                .collect(Collectors.toList());


    }
}
