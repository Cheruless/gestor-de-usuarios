package com.edutecno.proyecto.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
/**
 * Debe implementar una clase Usuario, en el modelo, con los siguientes
 * atributos: nombre, apellido, username, password, email. (todos de tipo String,
 * debidamente encapsulados).
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {
    private String nombre;
    private String apellido;
    private String username;
    private String password;
    private String email;
}
