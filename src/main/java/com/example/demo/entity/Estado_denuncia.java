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
@Table(name = "estado_denuncia")
public class Estado_denuncia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_estado_denuncia;

    @Column(name = "nombre_estado_denuncia", nullable = false, length = 100)
    private String nombre_estado_denuncia;

    @Column(name = "descripcion_estado_denuncia", nullable = false, length = 500)
    private String descripcion_estado_denuncia;

//    Se quita la relacion por temas de produccion

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "estado_denuncia", fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Denuncia> denuncias;

}
