package com.example.Auditoria;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class Auditoria {
    
    @Column(name = "fecha_registro", nullable = false, updatable = false)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime fechaRegistro;
    
    @Column(name = "fecha_modificacion")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime fechaModificacion;
    
    @Column(name = "usuario_registro")
    private String usuarioRegistro;
    
    @Column(name = "usuario_modificacion")
    private String usuarioModificacion;
}