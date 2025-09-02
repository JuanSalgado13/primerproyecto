package com.primerproyecto.primerproyecto.entity;

import java.sql.Timestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Builder;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
@Builder
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   
    private Long id;
   
    private String nombre;
   
    private String correo;
   
    private String clave;

    
    private Timestamp fechaCreacion;
}
