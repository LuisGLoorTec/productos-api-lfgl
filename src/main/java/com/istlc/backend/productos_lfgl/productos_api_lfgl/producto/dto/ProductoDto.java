package com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.dto;

import java.util.Set;

public class ProductoDto {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Boolean activo;
    private Set<String> categorias;

    public ProductoDto() {}

    public ProductoDto(Long id, String nombre, String descripcion, Double precio, Boolean activo, Set<String> categorias) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.activo = activo;
        this.categorias = categorias;
    }

    // Getters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public Double getPrecio() { return precio; }
    public Boolean getActivo() { return activo; }
    public Set<String> getCategorias() { return categorias; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public void setActivo(Boolean activo) { this.activo = activo; }
    public void setCategorias(Set<String> categorias) { this.categorias = categorias; }
}