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
@Table(name = "usuario")
public class Usuario extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_usuario;

    @Column(unique = true, nullable = false, length = 13)
    private String nombre_usu;

    @Column(unique = true, nullable = false, length = 13)
    private String contraseniaa_usu;

    @Column(name = "estado_usu", nullable = false, length = 20)
    private String estado_usu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_persona")
    private Persona persona;

    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "usuario", fetch = FetchType.LAZY)
    private List<UserRol> userRoles;

}
