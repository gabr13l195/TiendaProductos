package com.spring_app.Tienda.Servicio;


import com.spring_app.Tienda.Entidad.Cliente;
import com.spring_app.Tienda.Entidad.Factura;
import com.spring_app.Tienda.Entidad.Producto;
import com.spring_app.Tienda.Repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {
    @Autowired
    private ClienteRepositorio clienteRepositorio;

    public List<Cliente> listarCliente(){
        return clienteRepositorio.findAll();
    }

    public Optional<Cliente> buscarCliente(Long id){
        return clienteRepositorio.findById(id);
    }
    public void guardarCliente(Cliente cliente){
        clienteRepositorio.save(cliente);
    }

    public void eliminarCliente(Long id){
        clienteRepositorio.deleteById(id);
    }

    public List<Producto> buscarProductosPorCliente(Long clienteId) {
        return clienteRepositorio.findById(clienteId)
                .map(cliente -> cliente.getFacturas().stream()
                        .map(Factura::getProducto)
                        .distinct()
                        .toList()) // Devuelve productos únicos
                .orElse(List.of());
    }

    public List<Cliente> buscarClientesPorNombre(String nombre) {
        return clienteRepositorio.findAll().stream()
                .filter(cliente -> cliente.getNombre().toLowerCase().contains(nombre.toLowerCase()) ||
                        cliente.getApellido().toLowerCase().contains(nombre.toLowerCase()))
                .toList();
    }


    public ClienteRepositorio getClienteRepositorio() {
        return clienteRepositorio;
    }

    public void setClienteRepositorio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }
}
