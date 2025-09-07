package com.spring_app.Tienda.Controlador;


import com.spring_app.Tienda.Entidad.Producto;
import com.spring_app.Tienda.Servicio.FacturaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class FacturaControlador {

    @Autowired
    FacturaServicio facturaServicio;

    @GetMapping("/facturas")
    public String buscarProductosPorFacturas(@RequestParam(value = "numeroFactura", required = false)Long numeroFactura, Model model){
        if (numeroFactura!=null){
            List<Producto>productos = facturaServicio.buscarProductoByFactura(numeroFactura);
            model.addAttribute("productos", productos);
        }
        return "Factura/vistaFactura";
    }
}
