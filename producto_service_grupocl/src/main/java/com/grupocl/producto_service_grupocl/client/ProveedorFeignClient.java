package com.grupocl.producto_service_grupocl.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "proveedor-service-grupocl")
public interface ProveedorFeignClient {

    @GetMapping("/api-rest/v1/proveedores-productos")
    List<String> obtenerProductos();

    @GetMapping("/api-rest/v1/proveedores-mensaje")
    String obtenerMensaje();
}
