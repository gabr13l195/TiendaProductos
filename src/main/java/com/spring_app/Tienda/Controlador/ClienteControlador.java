package com.spring_app.Tienda.Controlador;

import com.spring_app.Tienda.Entidad.Cliente;
import com.spring_app.Tienda.Servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class ClienteControlador {

    // Inyección de dependencias para llamar a ClienteServicio
    @Autowired
    ClienteServicio clienteServicio;

    // LEER - Mostrar clientes con opción de búsqueda
    @GetMapping("/clientes")
    public String mostrarClientes(@RequestParam(name = "buscarCliente", required = false, defaultValue = "") String buscarCliente, Model model) {
        List<Cliente> clientes = clienteServicio.buscarClientesPorNombre(buscarCliente);
        model.addAttribute("buscarCliente", buscarCliente);
        model.addAttribute("clientes", clientes);
        return "Cliente/vistaClientes";
    }

    // CREAR - Formulario para nuevo cliente
    @GetMapping("/clientes/nuevo")
    public String formularioCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "Cliente/formularioCliente";
    }

    @PostMapping("/clientes/guardar")
    public String crearCliente(Cliente cliente) {
        clienteServicio.guardarCliente(cliente);
        return "redirect:/clientes";
    }

    // ACTUALIZAR - Formulario de edición
    @GetMapping("/clientes/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {
        Optional<Cliente> cliente = clienteServicio.buscarCliente(id);
        model.addAttribute("clientes", cliente.orElse(null));
        return "Cliente/formularioCliente";
    }

    // ELIMINAR
    @GetMapping("/clientes/eliminar/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        clienteServicio.eliminarCliente(id);
        return "redirect:/clientes";
    }
}

