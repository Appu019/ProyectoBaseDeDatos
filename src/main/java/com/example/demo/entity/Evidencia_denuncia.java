package com.example.demo.entity;


import com.example.Auditoria.Auditoria;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "evidencia_denuncia")
public class Evidencia_denuncia extends Auditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_evidencia_denuncia;

    @Column(name = "descripcion_evidencia_denuncia", nullable = false, length = 150)
    private String descripcion_evidencia_denuncia;

    @Column(name = "ruta_evidencia_denuncia", nullable = false, length = 255)
    private String ruta_evidencia_denuncia;

    @Column(name = "nombre_archivo_evidencia_denuncia", nullable = false, length = 100)
    private String nombre_archivo_evidencia_denuncia;

    @Column(name = "estado_evidencia_denuncia", nullable = false, length = 20)
    private String estado_evidencia_denuncia;

    @ManyToOne
    @JoinColumn(name = "id_denuncia")
    private Denuncia denuncia;



    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_evidencia")
    private Tipo_Evidencia tipo_evidencia;

}
