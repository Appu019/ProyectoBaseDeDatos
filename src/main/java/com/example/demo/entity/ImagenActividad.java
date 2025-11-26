package com.example.demo.entity;



import com.example.Auditoria.Auditoria;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "imagen_actividad")
public class ImagenActividad extends Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_imagen_actividad;

    @Column(name = "nombre_archivo", nullable = false)
    private String nombreArchivo;

    @Column(name = "ruta", nullable = false) // o almacenas el BLOB directamente si prefieres
    private String ruta; // ej. "uploads/actividades/123.jpg"

    // Opcional: si quieres guardar metadata
    @Column(name = "tipo_contenido")
    private String tipoContenido;

    @Column(name = "tamano")
    private Long tamano;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_actividad", nullable = false)
    private Actividad actividad;
}
