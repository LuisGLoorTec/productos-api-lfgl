package com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.controller;

import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.dto.ProductoCreateDto;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.entity.Producto;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @PostMapping
    public Producto crear(@Valid @RequestBody ProductoCreateDto dto) {
        return service.crearProducto(dto);
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }
}