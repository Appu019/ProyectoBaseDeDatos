package com.example.demo.entity;

import java.time.LocalDate;
import java.util.List;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonFormat;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "persona")
public class Persona extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_persona;

    @Column(name = "nombre_persona", nullable = false, length = 100)
    private String nombre_persona;

    @Column(name = "apellido_paterno", nullable = false, length = 100)
    private String apellido_paterno;

    @Column(name = "apellido_materno", length = 100)
    private String apellido_materno;

    @Column(name = "nmr_cel_persona", length = 20)
    private String nmr_cel_persona;

    @Column(name = "email_persona", nullable = false, length = 150, unique = true)
    private String email_persona;

    @Column(name = "genero_persona", length = 50)
    private String genero_persona;

    @Column(name = "ci_persona", nullable = false, length = 20, unique = true)
    private String ci_persona;

    @Column(name = "estado_persona", nullable = false, length = 20)
    private String estado_persona;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_nacimiento_persona;


    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Usuario> usuarios;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Estudiante> estudiantes;


    @OneToMany(cascade = CascadeType.ALL, mappedBy = "persona", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Docente> docentes;

}
