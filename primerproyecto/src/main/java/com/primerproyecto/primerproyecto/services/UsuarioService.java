package com.primerproyecto.primerproyecto.services;

import java.util.List;
import java.util.stream.Collectors;

import com.primerproyecto.primerproyecto.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.primerproyecto.primerproyecto.dto.UsuarioDTO;
import com.primerproyecto.primerproyecto.entity.Usuario;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /*
     * Metodo para listar todos los usuarios guardados en la base de datos
     */
    public List<UsuarioDTO> obtenerUsuarios() {
        return usuarioRepository.findAll()
                .stream()
                .map(usuario -> UsuarioDTO.builder()
                        .id(usuario.getId())
                        .nombre(usuario.getNombre())
                        .correo(usuario.getCorreo())
                        .clave(usuario.getClave())
                        .fechaCreacion(usuario.getFechaCreacion())
                        .build())
                .collect(Collectors.toList());
    }

    /*
     * Metodo para guardar un usuario nuevo
     */
    public UsuarioDTO guardarUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = Usuario.builder()
                .id(usuarioDTO.getId())
                .nombre(usuarioDTO.getNombre())
                .correo(usuarioDTO.getCorreo())
                .clave(usuarioDTO.getClave())
                .fechaCreacion(usuarioDTO.getFechaCreacion())
                .build();

        usuarioRepository.save(usuario);

        return UsuarioDTO.builder()
                .id(usuarioDTO.getId())
                .nombre(usuarioDTO.getNombre())
                .correo(usuarioDTO.getCorreo())
                .clave(usuarioDTO.getClave())
                .fechaCreacion(usuarioDTO.getFechaCreacion())
                .build();
    }

    // Obtener usuario por ID
    public UsuarioDTO obtenerUsuarioPorId(Long id) {
            Usuario usuario = usuarioRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));

            return UsuarioDTO.builder()
                            .id(usuario.getId())
                            .nombre(usuario.getNombre())
                            .correo(usuario.getCorreo())
                            .clave(usuario.getClave())
                            .fechaCreacion(usuario.getFechaCreacion())
                            .build();
    }

        /*
         * Metodo para actualizar un usuario existente
         */
    public UsuarioDTO actualizarUsuario(Long id, UsuarioDTO usuarioDTO) {
            Usuario usuario = usuarioRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));

            usuario.setNombre(usuarioDTO.getNombre());
            usuario.setCorreo(usuarioDTO.getCorreo());
            usuario.setClave(usuarioDTO.getClave());

            usuarioRepository.save(usuario);

            return UsuarioDTO.builder()
                            .id(usuario.getId())
                            .nombre(usuario.getNombre())
                            .correo(usuario.getCorreo())
                            .clave(usuario.getClave())
                            .fechaCreacion(usuario.getFechaCreacion())
                            .build();
    }

    // Eliminar usuario por ID
    public void eliminarUsuario(Long id) {
            Usuario usuario = usuarioRepository.findById(id)
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));
            usuarioRepository.delete(usuario);
    }
}
