package com.parqueo.usuario.repository;

import com.parqueo.usuario.model.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interfaz de Repositorio para la entidad Usuario.
 * 
 * Esta interfaz actúa como la capa de acceso a datos (Data Access Layer - DAL) para la entidad Usuario.
 * Al extender JpaRepository, Spring Data JPA proporciona automáticamente una implementación
 * con los métodos CRUD (Crear, Leer, Actualizar, Borrar) y otras operaciones comunes de base de datos.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Spring Data JPA también permite crear consultas personalizadas simplemente
    // declarando métodos con nombres que sigan una convención específica.
    
    /**
     * Busca un usuario por su dirección de correo electrónico.
     * Spring Data JPA implementará automáticamente este método basándose en su nombre.
     * @param correo El correo electrónico a buscar.
     * @return Un Optional que contiene al Usuario si se encuentra, o un Optional vacío si no.
     */
    Optional<Usuario> findByCorreo(String correo);

    /**
     * Busca un usuario por su número de cédula.
     * Spring Data JPA implementará automáticamente este método.
     * @param cedula La cédula a buscar.
     * @return Un Optional que contiene al Usuario si se encuentra, o un Optional vacío si no.
     */
    Optional<Usuario> findByCedula(String cedula);
}
