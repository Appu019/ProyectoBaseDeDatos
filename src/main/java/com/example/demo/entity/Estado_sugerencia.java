package com.example.demo.entity;

import com.example.Auditoria.Auditoria;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "estado_sugerencia")
public class Estado_sugerencia extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_estado_sugerencia;

    @Column(name = "nombre_estado_sugerencia", nullable = false, length = 100)
    private String nombre_estado_sugerencia;

    @Column(name = "descripcion_estado_sugerencia", nullable = false, length = 500)
    private String descripcion_estado_sugerencia;


//    Se quita la relacion por temas de produccion
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estado_sugerencia", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Sugerencia> sugerencias;
}
