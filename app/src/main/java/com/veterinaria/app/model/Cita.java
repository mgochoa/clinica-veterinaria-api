package com.veterinaria.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_hora")
    private LocalDateTime fechaHora;

    private String motivo;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    private String notas;

    @Column(name = "mascota_id")
    private Long mascotaId;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    // Enumeración para el estado de la cita
    public enum Estado {
        PROGRAMADA, EN_PROCESO, COMPLETADA, CANCELADA
    }

    // Constructores
    public Cita() {
        this.fechaCreacion = LocalDateTime.now();
        this.estado = Estado.PROGRAMADA;
    }

    public Cita(LocalDateTime fechaHora, String motivo, Long mascotaId) {
        this();
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.mascotaId = mascotaId;
    }

    public Cita(LocalDateTime fechaHora, String motivo, String notas, Long mascotaId) {
        this(fechaHora, motivo, mascotaId);
        this.notas = notas;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Long getMascotaId() {
        return mascotaId;
    }

    public void setMascotaId(Long mascotaId) {
        this.mascotaId = mascotaId;
    }

    public Long getIdMascota() {
        return mascotaId;
    }

    public void setIdMascota(Long idMascota) {
        this.mascotaId = idMascota;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isEmpty()) {
            return;
        }
        this.estado = Estado.valueOf(estado.toUpperCase());
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return "Cita{" +
                "id=" + id +
                ", fechaHora=" + fechaHora +
                ", motivo='" + motivo + '\'' +
                ", estado=" + estado +
                ", notas='" + notas + '\'' +
                ", mascotaId=" + mascotaId +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}