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
@Table(name = "tipo_denuncia")
public class Tipo_Denuncia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_tipo_denuncia;
    @Column(name = "nombre_tipo_denuncia", nullable = false, length = 150)
    private String nombre_tipo_denuncia;

    @Column(name = "descripcion_tipo_denuncia", nullable = false, length = 500)
    private String descripcion_tipo_denuncia;

    @Column(name = "estado_tipo_denuncia", nullable = false, length = 20)
    private String estado_tipo_denuncia;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tipo_denuncia", fetch = FetchType.LAZY)
    private List<Denuncia> denuncias;
}
