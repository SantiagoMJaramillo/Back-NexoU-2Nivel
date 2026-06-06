package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "devoluciones")
public class Devolucion {

    @Id
    @Column(name = "id_devolucion", length = 10)
    private String idDevolucion;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_reserva_libro")
    private ReservaLibro reservaLibro;

    @ManyToOne
    @JoinColumn(name = "id_reserva_equipo")
    private ReservaEquipo reservaEquipo;

    @Column(name = "nom_activo", length = 100, nullable = false)
    private String nomActivo;

    @Column(name = "tipo_activo", length = 20, nullable = false)
    private String tipoActivo;

    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion = LocalDate.now();

    @Column(name = "estado_activo_devuelto", length = 20, nullable = false)
    private String estadoActivoDevuelto;

    @Column(name = "observaciones", length = 500)
    private String observaciones;

    public Devolucion() {}

    public String getIdDevolucion() { return idDevolucion; }
    public void setIdDevolucion(String idDevolucion) { this.idDevolucion = idDevolucion; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public ReservaLibro getReservaLibro() { return reservaLibro; }
    public void setReservaLibro(ReservaLibro reservaLibro) { this.reservaLibro = reservaLibro; }

    public ReservaEquipo getReservaEquipo() { return reservaEquipo; }
    public void setReservaEquipo(ReservaEquipo reservaEquipo) { this.reservaEquipo = reservaEquipo; }

    public String getNomActivo() { return nomActivo; }
    public void setNomActivo(String nomActivo) { this.nomActivo = nomActivo; }

    public String getTipoActivo() { return tipoActivo; }
    public void setTipoActivo(String tipoActivo) { this.tipoActivo = tipoActivo; }

    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    public String getEstadoActivoDevuelto() { return estadoActivoDevuelto; }
    public void setEstadoActivoDevuelto(String estadoActivoDevuelto) { this.estadoActivoDevuelto = estadoActivoDevuelto; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}