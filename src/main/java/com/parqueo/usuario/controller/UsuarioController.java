package com.parqueo.usuario.controller;

import com.parqueo.usuario.model.Usuario;
import com.parqueo.usuario.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.security.Principal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    /**
     * Muestra la página de inicio con los datos del usuario autenticado.
     */
    @GetMapping({ "/", "/home" })
    public String showHomePage(Model model, Principal principal) {
        // Principal.getName() nos da el "username", que en nuestra app es el correo.
        Usuario usuario = usuarioService.findByCorreo(principal.getName());
        model.addAttribute("usuario", usuario);
        return "home";
    }

    @GetMapping("/registro")
    public String showRegistrationForm(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registerUser(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes) {
        try {
            usuarioService.registrarUsuario(usuario);
            redirectAttributes.addFlashAttribute("success", "¡Registro exitoso! Por favor, inicia sesión.");
            return "redirect:/login";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/registro";
        }
    }

    /**
     * Muestra la página de edición del perfil.
     */
    @GetMapping("/perfil")
    public String showProfilePage(Model model, Principal principal) {
        Usuario usuario = usuarioService.findByCorreo(principal.getName());
        model.addAttribute("usuario", usuario);
        return "perfil";
    }

    /**
     * Procesa la actualización de los datos del perfil.
     */
    @PostMapping("/perfil/actualizar")
    public String updateUser(
            @RequestParam String nuevoCorreo,
            @RequestParam String nuevoCelular,
            @RequestParam String nuevaContrasena,
            Principal principal, RedirectAttributes redirectAttributes,
            HttpServletRequest request, HttpServletResponse response) {
        
        String correoActual = principal.getName();
        boolean correoCambiado = !correoActual.equals(nuevoCorreo);

        try {
            usuarioService.actualizarPerfil(correoActual, nuevoCorreo, nuevoCelular, nuevaContrasena);
            
            // Si el usuario cambió su correo (que es su username), debemos cerrar su sesión
            // para que vuelva a iniciar sesión con las nuevas credenciales.
            if (correoCambiado) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                logoutHandler.logout(request, response, auth);
                redirectAttributes.addFlashAttribute("success", "¡Datos actualizados! Tu correo ha cambiado, por favor inicia sesión de nuevo.");
                return "redirect:/login";
            }

            redirectAttributes.addFlashAttribute("success", "¡Tus datos han sido actualizados exitosamente!");
            return "redirect:/perfil";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/perfil";
        }
    }
}
