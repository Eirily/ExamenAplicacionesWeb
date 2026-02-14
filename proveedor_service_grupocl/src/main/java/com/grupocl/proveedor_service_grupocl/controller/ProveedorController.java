package com.grupocl.proveedor_service_grupocl.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api-rest/v1")
public class ProveedorController {

    @GetMapping("/proveedores-productos")
    public List<String> obtenerProductos() {
        return List.of("Laptop", "Mouse", "Teclado", "Monitor", "Impresora");
    }

    @GetMapping("/proveedores-mensaje")
    public String mensaje() {
        return "Integración exitosa";
    }
}
