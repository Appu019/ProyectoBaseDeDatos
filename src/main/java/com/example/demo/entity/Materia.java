package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "materia")
public class Materia extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_materia;

    @Column(name = "nombre_materia", nullable = false, length = 100)
    private String nombre_materia;

    @Column(name = "estado_materia", nullable = false, length = 50)
    private String estado_materia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_carrera")
    private Tipo_Carrera tipo_carrera;

    // ✅ RELACIÓN CORREGIDA
    @JsonIgnore
    @OneToMany(mappedBy = "materia", fetch = FetchType.LAZY) // ← "materia", no "actividad"
    private List<Actividad> actividades;
}