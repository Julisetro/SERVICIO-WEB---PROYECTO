package security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad principal para la aplicación web.
 * Se cambia el enfoque de una API REST stateless (con JWT) a una aplicación
 * web stateful (con sesiones y formularios de login).
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Ya no necesitamos el filtro JWT, por lo que se elimina la inyección.
    public SecurityConfig() {
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Deshabilitado por simplicidad, no recomendado en producción.
            .authorizeHttpRequests(auth -> auth
                // Permitir acceso público a la página de registro, login y recursos estáticos (CSS, JS).
                .requestMatchers("/registro", "/login", "/css/**", "/js/**").permitAll()
                // Permitir acceso a la consola H2 (solo para desarrollo).
                .requestMatchers("/h2-console/**").permitAll()
                // Cualquier otra petición debe ser autenticada.
                .anyRequest().authenticated()
            )
            // Configuración del formulario de login.
            .formLogin(form -> form
                .loginPage("/login") // Especifica la URL de nuestra página de login personalizada.
                .defaultSuccessUrl("/home", true) // Redirige a /home si el login es exitoso.
                .permitAll() // Permite a todos los usuarios ver la página de login.
            )
            // Configuración del logout.
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout") // Redirige a la página de login con un parámetro.
                .permitAll() // Permite a todos los usuarios hacer logout.
            )
            // Necesario para que la consola H2 funcione correctamente.
            .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()));

        // Ya no se añade el filtro JWT, Spring Security manejará la sesión.
        return http.build();
    }
}