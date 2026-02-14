package com.grupocl.producto_service_grupocl.controller;

import com.grupocl.producto_service_grupocl.client.ProveedorFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api-rest/v1")
public class ProductoController {

    @Autowired
    private ProveedorFeignClient proveedorFeignClient;

    @GetMapping("/productos")
    public List<String> productos() {
        return proveedorFeignClient.obtenerProductos();
    }

    @GetMapping("/categorias")
    public List<String> categorias() {

        List<String> categorias = new ArrayList<>();
        categorias.add("Electrodomésticos");
        categorias.add("Hogar");
        categorias.add("Muebles");
        categorias.add("Tecnológico");
        categorias.add("Otros");

        categorias.add(proveedorFeignClient.obtenerMensaje());

        return categorias;
    }
}