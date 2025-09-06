package com.parqueo.usuario.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Collection;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


/**
 * Representa un usuario en el sistema.
 * Esta clase es una entidad JPA para la persistencia en la base de datos
 * y también implementa UserDetails para integrarse con Spring Security.
 * Contiene todos los campos requeridos por el proyecto.
 */
@Entity
@Table(name = "usuarios")
public class Usuario implements UserDetails {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "La cédula no puede estar vacía")
    @Column(nullable = false, unique = true)
    private String cedula;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    @Column(nullable = false)
    private String apellido;
    
    @NotBlank(message = "El celular no puede estar vacío")
    @Column(nullable = false)
    private String celular;

    @NotBlank(message = "El correo no puede estar vacío")
    @Email(message = "El formato del correo no es válido")
    @Column(nullable = false, unique = true)
    private String correo;
    
    @NotBlank(message = "La contraseña no puede estar vacía")
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Column(nullable = false)
    private String contrasena;
    
    @Column(nullable = false)
    private String rol;
    
    /**
     * Constructor por defecto requerido por JPA.
     */
    public Usuario(){
    }
    
    // --- Getters y Setters ---
    public Long getId(){
        return id;
    }
    
    public void setId(Long id){
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }
    
    public String getCorreo(){
        return correo;
    }
    
    public void setCorreo(String correo){
        this.correo = correo;
    }
    
    public String getContrasena(){
        return contrasena;
    }
    
    public void setContrasena(String contrasena){
        this.contrasena = contrasena;
    }
    
    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    // --- Métodos de la interfaz UserDetails ---
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority(rol));
    }
    
    @Override
    public String getPassword(){
        return this.contrasena;
    }
    
    @Override
    public String getUsername(){
        // El correo se usara como el "username" para el login
        return this.correo;
    }
    
    @Override
    public boolean isAccountNonExpired(){
        //Las cuentas no expiran
        return true;
    }
    
    @Override
    public boolean isAccountNonLocked(){
        //Las cuentas no se bloquean
        return true;
    }
    
    @Override
    public boolean isCredentialsNonExpired(){
        //Las credenciales no expiran
        return true;
    }
    
    @Override
    public boolean isEnabled(){
        //Las cuentas estan siempre habilitadas
        return true;
    }
}
