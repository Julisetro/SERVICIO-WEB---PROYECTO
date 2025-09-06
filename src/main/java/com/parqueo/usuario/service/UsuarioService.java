package com.parqueo.usuario.service;

import com.parqueo.usuario.model.Usuario;
import com.parqueo.usuario.repository.UsuarioRepository;
import java.util.Optional;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Capa de servicio para la lógica de negocio relacionada con los Usuarios.
 * Ahora incluye la lógica para el registro y la actualización de datos del perfil.
 */
@Service
public class UsuarioService {

  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;

  public UsuarioService(
    UsuarioRepository usuarioRepository,
    PasswordEncoder passwordEncoder
  ) {
    this.usuarioRepository = usuarioRepository;
    this.passwordEncoder = passwordEncoder;
  }

  /**
   * Registra un nuevo usuario en la base de datos.
   * Valida que la cédula y el correo no existan previamente.
   * Asigna el rol "ROLE_USER" por defecto y hashea la contraseña.
   *
   * @param usuario El objeto Usuario a guardar.
   * @return El usuario guardado.
   * @throws IllegalStateException si la cédula o el correo ya están registrados.
   */
  @Transactional
  public Usuario registrarUsuario(Usuario usuario) {
    if (usuarioRepository.findByCedula(usuario.getCedula()).isPresent()) {
        throw new IllegalStateException("Ya existe un usuario registrado con la cédula: " + usuario.getCedula());
    }
    if (usuarioRepository.findByCorreo(usuario.getCorreo()).isPresent()) {
        throw new IllegalStateException("Ya existe un usuario registrado con el correo: " + usuario.getCorreo());
    }

    // Asignar rol por defecto a los nuevos usuarios
    usuario.setRol("ROLE_USER");

    // Hashear la contraseña antes de guardar
    String contrasenaHasheada = passwordEncoder.encode(usuario.getContrasena());
    usuario.setContrasena(contrasenaHasheada);

    return usuarioRepository.save(usuario);
  }

  /**
   * Actualiza los datos de un usuario existente.
   *
   * @param correoActual El correo del usuario a modificar.
   * @param nuevoCorreo El nuevo correo (si se cambia).
   * @param nuevoCelular El nuevo celular.
   * @param nuevaContrasena La nueva contraseña (si se cambia, en texto plano).
   * @return El usuario actualizado.
   * @throws UsernameNotFoundException si no se encuentra el usuario.
   * @throws IllegalStateException si el nuevo correo ya está en uso por otro usuario.
   */
  @Transactional
  public Usuario actualizarPerfil(String correoActual, String nuevoCorreo, String nuevoCelular, String nuevaContrasena) {
    Usuario usuario = usuarioRepository.findByCorreo(correoActual)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

    // Validar si el nuevo correo ya está en uso por OTRO usuario
    if (nuevoCorreo != null && !nuevoCorreo.isEmpty() && !nuevoCorreo.equals(correoActual)) {
        Optional<Usuario> usuarioExistente = usuarioRepository.findByCorreo(nuevoCorreo);
        if (usuarioExistente.isPresent() && !usuarioExistente.get().getId().equals(usuario.getId())) {
            throw new IllegalStateException("El nuevo correo ya está registrado por otro usuario.");
        }
        usuario.setCorreo(nuevoCorreo);
    }

    // Actualizar celular
    if (nuevoCelular != null && !nuevoCelular.isEmpty()) {
        usuario.setCelular(nuevoCelular);
    }

    // Actualizar contraseña si se proporcionó una nueva
    if (nuevaContrasena != null && !nuevaContrasena.isEmpty()) {
        usuario.setContrasena(passwordEncoder.encode(nuevaContrasena));
    }

    return usuarioRepository.save(usuario);
  }

  /**
   * Busca un usuario por su correo electrónico.
   *
   * @param correo El correo a buscar.
   * @return El objeto Usuario encontrado.
   * @throws UsernameNotFoundException si no se encuentra el usuario.
   */
  public Usuario findByCorreo(String correo) {
      return usuarioRepository.findByCorreo(correo)
              .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con el correo: " + correo));
  }
}
