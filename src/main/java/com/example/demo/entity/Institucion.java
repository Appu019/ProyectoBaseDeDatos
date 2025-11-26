package com.example.demo.entity;

import java.time.LocalDate;
import java.util.List;

import com.example.Auditoria.Auditoria; // 👈 ¡Importante! Extiende Auditoria si lo necesitas
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "institucion")
public class Institucion extends Auditoria { 

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_institucion")
    private Long idInstitucion;

    @Column(name = "nombre_institucion", nullable = false, length = 200)
    private String nombreInstitucion;

    @Column(name = "sigla", length = 20, unique = true)
    private String sigla;

    @Column(name = "ruc", length = 20, unique = true) 
    private String ruc;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "email_institucional", length = 150)
    private String emailInstitucional;

    @Column(name = "pagina_web", length = 255)
    private String paginaWeb;

    @Column(name = "tipo_institucion", length = 50) 
    private String tipoInstitucion;

    @Column(name = "estado", nullable = false, length = 20)
    private String estado; 

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    // ✅ Relación con Actividades
    @OneToMany(mappedBy = "institucion", cascade = { CascadeType.PERSIST,
            CascadeType.MERGE }, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Actividad> actividades;

    // 👇 Opcional: Otras relaciones comunes

}