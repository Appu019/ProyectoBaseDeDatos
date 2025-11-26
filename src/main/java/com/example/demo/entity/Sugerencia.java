package com.example.demo.entity;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@Table(name = "sugerencia")
public class Sugerencia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_sugerencia;
    
    @Column(name = "titulo_sugerencia", nullable = false, length = 200)
    private String titulo_sugerencia;

    @Column(name = "descripcion_sugerencia", nullable = false, length = 1000)
    private String descripcion_sugerencia;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_sugerencia;

//    @Column(name = "estado_sugerencia", nullable = false, length = 50)
//    private String estado_sugerencia;

//    Se quita el atributo
//    Se controla por medio de la entidad, asi se puede manejar mas de un estado y se puede implementar filtros por estado


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_sugerencia")
    private Tipo_Sugerencia tipo_sugerencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;


//    Se quita la relacion por temas de produccion
    @ManyToOne
    @JoinColumn(name = "id_estado_sugerencia")
    private Estado_sugerencia estado_sugerencia;


}