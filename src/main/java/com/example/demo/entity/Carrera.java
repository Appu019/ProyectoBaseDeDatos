package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import com.example.Auditoria.Auditoria;



@Entity
@Getter
@Setter
@Table(name = "carrera")
public class Carrera extends Auditoria  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_carrera;

    @Column(name = "nombre_carrera", nullable = false, length = 100)
    private String nombre_carrera;

    @Column(name = "estado_carrera", nullable = false, length = 50)
    private String estado_carrera;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_facultad")
    private Facultad facultad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_carrera")
    private Tipo_Carrera tipo_carrera;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;

}
