package com.edutecno.proyecto.controlador;

import com.edutecno.proyecto.modelo.Usuario;
import com.edutecno.proyecto.servicio.IUsuarioServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Controlador {
    @Autowired
    IUsuarioServicio usuarioServicio;

    @GetMapping("/")
    public ModelAndView inicio() {
        ModelAndView mv = new ModelAndView("index");
        mv.addObject("ver", true);
        mv.addObject("habilitado", false);
        return mv;
    }

    @GetMapping("/agregar")
    public ModelAndView agregarUsuario(@RequestParam String nombre, @RequestParam String apellido,
                                       @RequestParam String usuario, @RequestParam String contrasena,
                                       @RequestParam String email) {
        ModelAndView mv = new ModelAndView("index");
        Usuario nuevoUsuario = usuarioServicio.revisarUsuario(nombre, apellido, usuario, contrasena, email);
        if (nuevoUsuario != null) {
            mv.addObject("usuario", nuevoUsuario);
            mv.addObject("habilitado", true);
        } else {
            mv.addObject("habilitado", false);
            mv.addObject("error", true);
        }
        return mv;
    }

    @PostMapping("/registrar")
    public ModelAndView registrarUsuario(@ModelAttribute("usuario") Usuario usuario) {
        usuarioServicio.agregarUsuario(usuario);
        ModelAndView mv = new ModelAndView("redirect:/");
        return mv;
    }

    @GetMapping("/ver-usuarios")
    public ModelAndView verUsuarios() {
        ModelAndView mv = new ModelAndView("lista-usuarios");
        mv.addObject("usuarios", usuarioServicio.obtenerUsuarios());
        return mv;
    }

    @GetMapping("/editar/{username}")
    public ModelAndView editarUsuario(@PathVariable String username) {
        ModelAndView mv = new ModelAndView("editar");
        mv.addObject("usuario", usuarioServicio.obtenerUsuarioPorUsername(username));
        return mv;
    }

    @PostMapping("/editar")
    public ModelAndView editarUsuario(@ModelAttribute("usuario") Usuario usuarioModificar) {
        ModelAndView mv = new ModelAndView("redirect:/ver-usuarios");
        usuarioServicio.modificarUsuario(usuarioModificar);
        return mv;
    }

    @GetMapping("/eliminar/{username}")
    public ModelAndView eliminarUsuario(@PathVariable String username) {
        ModelAndView mv = new ModelAndView("eliminar");
        mv.addObject("usuario", usuarioServicio.obtenerUsuarioPorUsername(username));
        return mv;
    }

    @PostMapping("/eliminar")
    public ModelAndView eliminarUsuario(@ModelAttribute("usuario") Usuario usuario) {
        ModelAndView mv = new ModelAndView("redirect:/ver-usuarios");
        usuarioServicio.eliminarUsuario(usuario);
        return mv;
    }


}
