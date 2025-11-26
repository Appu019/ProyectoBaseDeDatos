package com.example.demo.entity;

import java.util.List;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "tipo_evidencia")
public class Tipo_Evidencia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_tipo_evidencia;



    @Column(name = "descripcion_tipo_evidencia", nullable = false, length = 500)
    private String descripcion_tipo_evidencia;

    @Column(name = "estado_tipo_evidencia", nullable = false, length = 20)
    private String estado_tipo_evidencia;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipo_evidencia", fetch = FetchType.LAZY)
    private List<Evidencia_denuncia> evidencia_denuncias;
}