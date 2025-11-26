package com.example.demo.entity;

import com.example.Auditoria.Auditoria;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "tipo_evento")
public class Tipo_Actividad extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_tipo_evento;

    @Column(name = "tipo_actividad", length = 100)
    private String nombre_tipo_actividad;

    @Column(name = "descripcion_tipo_actividad", length = 255)
    private String descripcion_tipo_actividad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_actividad")
    private  Actividad actividad;
}
