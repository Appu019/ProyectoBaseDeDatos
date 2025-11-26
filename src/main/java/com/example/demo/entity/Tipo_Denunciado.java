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
@Table(name = "tipo_denunciado")
public class Tipo_Denunciado extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_tipo_denunciado;

    @Column(name = "nombre_tipo_denunciado", nullable = false, length = 150)
    private String nombre_tipo_denunciado;

    @Column(name = "estado_tipo_denunciado", nullable = false, length = 20)
    private String estado_tipo_denunciado;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipo_denunciado", fetch = FetchType.LAZY)
    private List<Denuncia> denuncias;
}
