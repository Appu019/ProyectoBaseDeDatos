package com.example.demo.entity;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "tipo_carrera")
public class Tipo_Carrera  extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_tipo_carrera;

    @Column(name = "nombre_tipo_carrera", nullable = false, length = 100)
    private String nombre_tipo_carrera;

    @Column(name = "estado_tipo_carrera", nullable = false, length = 50)
    private String estado_tipo_carrera;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipo_carrera", fetch = FetchType.LAZY)

    private List<Carrera> carreras;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipo_carrera", fetch = FetchType.LAZY)
    private List<Materia> materias;

}
