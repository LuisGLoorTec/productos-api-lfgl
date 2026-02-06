package com.istlc.backend.productos_lfgl.productos_api_lfgl.producto.dto;
import jakarta.validation.constraints.*;
import java.util.Set;

public class ProductoCreateDto {
    @NotBlank(message = "nombre obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "precio obligatorio")
    @Positive(message = "precio mayor a 0")
    private Double precio;

    @NotNull(message = "estado activo obligatorio")
    private Boolean activo;

    private Set<String> categorias;

    public ProductoCreateDto() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
    public Set<String> getCategorias() { return categorias; }
    public void setCategorias(Set<String> categorias) { this.categorias = categorias; }
}