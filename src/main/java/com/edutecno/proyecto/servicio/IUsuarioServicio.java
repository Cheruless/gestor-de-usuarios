package com.edutecno.proyecto.servicio;

import com.edutecno.proyecto.modelo.Usuario;

import java.util.List;

public interface IUsuarioServicio {
    public Usuario revisarUsuario(String nombre, String apellido, String username, String password, String email);
    public void agregarUsuario(Usuario usuario);
    public void eliminarUsuario(Usuario usuario);
    public void modificarUsuario(Usuario usuario);
    public List<Usuario> obtenerUsuarios();
    public Usuario obtenerUsuarioPorUsername(String username);
}
