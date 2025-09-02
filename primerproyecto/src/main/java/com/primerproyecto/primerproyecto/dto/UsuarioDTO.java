package com.primerproyecto.primerproyecto.dto;

import java.sql.Timestamp;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioDTO {
  
    private Long id;
   
    private String nombre;
   
    private String correo;
   
    private String clave;

   
    private Timestamp fechaCreacion;
}
