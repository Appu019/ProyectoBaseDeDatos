package com.example.demo.entity;

import java.util.List;

import com.example.Auditoria.Auditoria;
//import com.lafull.v1.config.Auditoria;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "estudiante")
public class Estudiante extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_estudiante;

    @Column(unique = true, nullable = false, length = 13)
    private int ru_estudiante;

    @Column(name = "estado_estudiante", nullable = false, length = 100)
    private String estado_estudiante;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_persona")
    private Persona persona;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estudiante", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Denuncia> denuncias;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estudiante", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Sugerencia> sugerencias;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estudiante", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Carrera> carreras;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estudiante", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Actividad> actividades;


}
