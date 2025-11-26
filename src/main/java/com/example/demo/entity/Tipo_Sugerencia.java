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
@Table(name = "tipo_sugerencia")
public class Tipo_Sugerencia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_sugerencia")
    private Long id_tipo_sugerencia;

    @Column(name = "nombre_tipo_sugerencia", nullable = false, length = 150)
    private String nombre_tipo_sugerencia;

    @Column(name = "descripcion_tipo_sugerencia", length = 255)
    private String descripcion_tipo_sugerencia;

    @Column(name = "estado_tipo_sugerencia", nullable = false, length = 20)
    private String estado_tipo_sugerencia;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipo_sugerencia", fetch = FetchType.LAZY)
    private List<Sugerencia> sugerencias;

}
