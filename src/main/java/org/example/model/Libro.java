package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @Column(name = "id_libro", length = 5)
    private String idLibro;

    @Column(name = "nom_libro", length = 100, nullable = false)
    private String nomLibro;

    @Column(name = "autor", length = 100)
    private String autor;

    @Column(name = "editorial", length = 100)
    private String editorial;

    @Column(name = "isbn", length = 20, unique = true)
    private String isbn;

    @Column(name = "categoria", length = 100)
    private String categoria;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "imagen_url", length = 500)
    private String imagenUrl;

    @Column(name = "ubicacion_fisica", length = 100)
    private String ubicacionFisica;

    @Column(name = "cantidad_total", nullable = false)
    private Integer cantidadTotal = 1;

    @Column(name = "cantidad_disponible", nullable = false)
    private Integer cantidadDisponible = 1;

    @Column(name = "dias_prestamo_max", nullable = false)
    private Integer diasPrestamoMax = 7;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    public Libro() {}

    public String getIdLibro() { return idLibro; }
    public void setIdLibro(String idLibro) { this.idLibro = idLibro; }

    public String getNomLibro() { return nomLibro; }
    public void setNomLibro(String nomLibro) { this.nomLibro = nomLibro; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getUbicacionFisica() { return ubicacionFisica; }
    public void setUbicacionFisica(String ubicacionFisica) { this.ubicacionFisica = ubicacionFisica; }

    public Integer getCantidadTotal() { return cantidadTotal; }
    public void setCantidadTotal(Integer cantidadTotal) { this.cantidadTotal = cantidadTotal; }

    public Integer getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(Integer cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public Integer getDiasPrestamoMax() { return diasPrestamoMax; }
    public void setDiasPrestamoMax(Integer diasPrestamoMax) { this.diasPrestamoMax = diasPrestamoMax; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}