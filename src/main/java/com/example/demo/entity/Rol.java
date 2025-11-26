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
@Table(name = "rol")
public class Rol extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_rol;

    @Column(name = "nombre_rol", nullable = false, length = 100)
    private String nombre_rol;

    @Column(name = "estado_rol", nullable = false, length = 20)
    private String estado_rol;

    //atributos de relacion
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "rol", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<UserRol> userRoles;

}
