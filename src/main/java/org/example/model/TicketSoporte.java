package org.example.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tickets_soporte")
public class TicketSoporte {

    @Id
    @Column(name = "id_ticket", length = 10)
    private String idTicket;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(name = "categoria", length = 50, nullable = false)
    private String categoria = "Otro";

    @Column(name = "descripcion_ticket", length = 500, nullable = false)
    private String descripcionTicket;

    @Column(name = "prioridad", length = 10, nullable = false)
    private String prioridad = "Media";

    @Column(name = "estado_ticket", length = 20, nullable = false)
    private String estadoTicket = "Abierto";

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion = LocalDate.now();

    @Column(name = "fecha_resolucion")
    private LocalDate fechaResolucion;

    public TicketSoporte() {}

    public String getIdTicket() { return idTicket; }
    public void setIdTicket(String idTicket) { this.idTicket = idTicket; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescripcionTicket() { return descripcionTicket; }
    public void setDescripcionTicket(String descripcionTicket) { this.descripcionTicket = descripcionTicket; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getEstadoTicket() { return estadoTicket; }
    public void setEstadoTicket(String estadoTicket) { this.estadoTicket = estadoTicket; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDate getFechaResolucion() { return fechaResolucion; }
    public void setFechaResolucion(LocalDate fechaResolucion) { this.fechaResolucion = fechaResolucion; }
}