package com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.service;

import com.istlc.backend.productos_lfgl.productos_api_lfgl.categoria.entity.Categoria;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.categoria.repository.CategoriaRepository;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.common.exception.ResourceNotFoundException;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.dto.ProductoCreateDto;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.entity.Producto;
import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import java.util.Set;

@Service
public class ProductoService {
    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;

    public ProductoService(ProductoRepository p, CategoriaRepository c) {
        this.productoRepo = p;
        this.categoriaRepo = c;
    }

    public Producto crearProducto(ProductoCreateDto dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setActivo(dto.getActivo());

        // Lógica: Buscar categoría por nombre, si no existe, crearla [cite: 87, 90]
        Set<Categoria> categorias = dto.getCategorias().stream().map(nombre ->
                categoriaRepo.findByNombre(nombre)
                        .orElseGet(() -> categoriaRepo.save(new Categoria(null, nombre)))
        ).collect(Collectors.toSet());

        producto.setCategorias(categorias);
        return productoRepo.save(producto);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + id + " no existe"));
    }
}