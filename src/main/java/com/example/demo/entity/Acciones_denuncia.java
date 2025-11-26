package com.example.demo.entity;

import com.example.Auditoria.Auditoria;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "acciones_denuncia")
public class Acciones_denuncia extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_acciones_denuncia;

    @Column(name = "descripcion_accion", nullable = false, columnDefinition = "TEXT")
    private String descripcion_accion;

    @Column(name = "fecha_accion", nullable = false)
    private LocalDateTime fecha_accion;

    @Column(name = "estado_accion", nullable = false, length = 50)
    private String estado_accion; // Ej: "Pendiente", "En proceso", "Resuelta"

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_denuncia", nullable = false)
    private Denuncia denuncia;

}