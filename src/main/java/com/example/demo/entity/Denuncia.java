package com.example.demo.entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "denuncia")
public class Denuncia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_denuncia;

    @Column(name = "titulo_denuncia", nullable = false, length = 100)
    private String titulo_denuncia;

    @Column(name = "descripcion_denuncia", nullable = false, length = 255)
    private String descripcion_denuncia;


    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime fecha_denuncia;


    @ManyToOne
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;


    @ManyToOne
    @JoinColumn(name = "id_tipo_denuncia")
    private Tipo_Denuncia tipo_denuncia;


    @OneToMany(cascade = CascadeType.ALL, mappedBy = "denuncia", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Evidencia_denuncia> evidencia_denuncia;


    @OneToMany(cascade = CascadeType.ALL, mappedBy = "denuncia", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Acciones_denuncia> acciones_denuncias;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_Tipo_denunciado")
    private Tipo_Denunciado tipo_denunciado;

    //    Se quita la relacion por temas de produccion
    @ManyToOne
    @JoinColumn(name = "id_estado_denuncia")
    private Estado_denuncia estado_denuncia;

}
