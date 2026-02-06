package com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.repository;

import com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}