package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "equipos_tecnologicos")
public class EquipoTecnologico {

    @Id
    @Column(name = "id_equipo", length = 20)
    private String idEquipo;

    @Column(name = "nom_equipo", length = 100, nullable = false)
    private String nomEquipo;

    @Column(name = "marca", length = 100)
    private String marca;

    @Column(name = "modelo", length = 100)
    private String modelo;

    @Column(name = "tipo_equipo", length = 50)
    private String tipoEquipo;

    @Column(name = "especificaciones", length = 500)
    private String especificaciones;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "imagen_url", length = 500)
    private String imagenUrl;

    @Column(name = "accesorios", length = 500)
    private String accesorios;

    @Column(name = "cantidad_total", nullable = false)
    private Integer cantidadTotal = 1;

    @Column(name = "cantidad_disponible", nullable = false)
    private Integer cantidadDisponible = 1;

    @Column(name = "duracion_maxima_hrs", nullable = false)
    private Double duracionMaximaHrs = 4.0;

    @Column(name = "estado_equipo", length = 20, nullable = false)
    private String estadoEquipo = "Bueno";

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    public EquipoTecnologico() {}

    public String getIdEquipo() { return idEquipo; }
    public void setIdEquipo(String idEquipo) { this.idEquipo = idEquipo; }

    public String getNomEquipo() { return nomEquipo; }
    public void setNomEquipo(String nomEquipo) { this.nomEquipo = nomEquipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getTipoEquipo() { return tipoEquipo; }
    public void setTipoEquipo(String tipoEquipo) { this.tipoEquipo = tipoEquipo; }

    public String getEspecificaciones() { return especificaciones; }
    public void setEspecificaciones(String especificaciones) { this.especificaciones = especificaciones; }

    public Integer getCantidadTotal() { return cantidadTotal; }
    public void setCantidadTotal(Integer cantidadTotal) { this.cantidadTotal = cantidadTotal; }

    public Integer getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(Integer cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public Double getDuracionMaximaHrs() { return duracionMaximaHrs; }
    public void setDuracionMaximaHrs(Double duracionMaximaHrs) { this.duracionMaximaHrs = duracionMaximaHrs; }

    public String getEstadoEquipo() { return estadoEquipo; }
    public void setEstadoEquipo(String estadoEquipo) { this.estadoEquipo = estadoEquipo; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}