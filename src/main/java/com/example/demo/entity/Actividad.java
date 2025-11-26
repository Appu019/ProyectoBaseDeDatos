package com.example.demo.entity;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "actividad")
public class Actividad extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_actividad;

    @Column(name = "nombre_actividad", nullable = false, length = 100)
    private String nombre_actividad;

    @Column(name = "descripcion_actividad", nullable = false, length = 255)
    private String descripcion_actividad;

    @Column(name = "responsable", length = 100)
    private String responsable;

    @Column(name = "enlace_externo", length = 255)
    private String enlaceExterno;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_actividad;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "actividad", fetch = FetchType.LAZY)
    private List<Tipo_Actividad> actividades;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;

    @OneToMany(mappedBy = "actividad", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<ImagenActividad> imagenes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_institucion")
    private Institucion institucion;

 // ✅ Relación con Materia — YA ESTÁ BIEN
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_materia")
    private Materia materia;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_docente")
    private Docente docente;

    // Relacion con materia y docente si es necesario
}
