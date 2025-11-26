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
@Table(name = "facultad")
public class Facultad extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_facultad;

    @Column(name = "nombre_facultad", length = 250, nullable = false)
    private String nombre_facultad;

    @Column(name = "estado_facultad", length = 50, nullable = false)
    private String estado_facultad;


    @OneToMany(cascade = CascadeType.ALL, mappedBy = "facultad", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Carrera> carreras;

/*
persona
denuncia
facultad
materia
tipo denuncia
tipo denunciado
tipo evidencia
sugerencia
carrera
estudiante
tipo carrera
estado denuncia
estado sugerencia
tipo sugerencia
evidencia denuncia



*/
}
