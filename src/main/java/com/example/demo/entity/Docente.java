package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Getter
@Setter
@Table(name = "docente")
public class Docente extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_docente")
    private Long id_docente;

    @Column(name = "codigo_docente", unique = true, nullable = false, length = 20)
    private String codigoDocente;

    @Column(name = "titulo_academico", length = 100)
    private String tituloAcademico;

    @Column(name = "especialidad", length = 150)
    private String especialidad;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDate fechaContratacion;

    @Column(name = "estado_docente", nullable = false, length = 20)
    private String estadoDocente;

    @Column(name = "tipo_contrato", length = 50)
    private String tipoContrato;

    // Relación con Persona
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_persona", nullable = false)
    private Persona persona;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "docente", fetch = FetchType.LAZY)
    private List<Actividad> actividades;

}