package com.example.demo.entity;


import com.example.Auditoria.Auditoria;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "userRol")
public class UserRol extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_user_Rol;

    @Column(name = "nombre_rol", nullable = false, length = 100)
    private String nombre_Rol;

    @Column(name = "estado_rol", nullable = false, length = 20)
    private String estado_Rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rol")
    private Rol rol;
}
