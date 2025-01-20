package com.edutecno.proyecto.servicio;

import com.edutecno.proyecto.modelo.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioServicioImpl implements IUsuarioServicio {

    List<Usuario> listUsuarios;

    public UsuarioServicioImpl() {
        this.listUsuarios = new ArrayList<>();
    }

    /**
     * Revisa los datos de un usuario, validando el nombre, apellido, username, contraseña y email.
     *
     * @param nombre   Debe contener solo letras.
     * @param apellido Debe contener solo letras.
     * @param username Debe contener letras y números, no puede contener espacios
     *                 y no debe estar en la lista.
     * @param password Debe tener al menos 10 caracteres, contener al menos una mayúscula,
     *                 un número y al menos un símbolo especial.
     * @param email    Debe tener un formato válido con caracteres alfanuméricos,
     *                 y permitir puntos, guiones y guiones bajos.
     * @return Un objeto {@link Usuario} con los datos proporcionados si todos los parámetros son válidos, o {@code
     * null}
     * si alguna de las validaciones falla.
     */
    @Override
    public Usuario revisarUsuario(String nombre, String apellido, String username, String password, String email) {
        if (nombre.matches("[a-zA-Z]+")
                && apellido.matches("[a-zA-Z]+")
                && (username.matches("[a-zA-Z0-9]+")
                && !username.contains(" ")
        )
                && (password.length() >= 10
                && password.matches(".*[A-Z].*")
                && password.matches(".*\\d.*")
                && password.chars().anyMatch(c -> !Character.isLetterOrDigit(c))
        )
                && email.matches("[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")
        ) {
            for (Usuario u : this.listUsuarios)
                if (u.getUsername().equals(username))
                    return null;
            Usuario user = new Usuario(nombre, apellido, username, password, email);
            return user;
        }
        return null;
    }

    /**
     * Agrega un usuario a la lista de usuarios
     *
     * @param usuario Se entrega el objeto a agregar
     */
    @Override
    public void agregarUsuario(Usuario usuario) {
        listUsuarios.add(usuario);
    }

    @Override
    public void eliminarUsuario(Usuario usuarioEliminar) {
        for (Usuario u : listUsuarios)
            if(u.getUsername().equals(usuarioEliminar.getUsername())){
                listUsuarios.remove(u);
                return;
            }
    }

    @Override
    public void modificarUsuario(Usuario usuarioDatosModificados) {
        for (Usuario u : this.listUsuarios) {
            if (u.getUsername().equals(usuarioDatosModificados.getUsername())){
                u.setNombre(usuarioDatosModificados.getNombre());
                u.setApellido(usuarioDatosModificados.getApellido());
                u.setUsername(usuarioDatosModificados.getUsername());
                u.setPassword(usuarioDatosModificados.getPassword());
                u.setEmail(usuarioDatosModificados.getEmail());
                return;
            }
        }
    }

    @Override
    public List<Usuario> obtenerUsuarios() {
        return listUsuarios;
    }

    @Override
    public Usuario obtenerUsuarioPorUsername(String username) {
        for (Usuario u : this.listUsuarios)
            if (u.getUsername().equals(username))
                return u;
        return new Usuario();
    }
}
