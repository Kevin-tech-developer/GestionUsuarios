package com.puntosalud.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.puntosalud.models.Usuario;

public class UsuarioRepository {
    private Map<String, Usuario> usuarios;

    public UsuarioRepository(){
        this.usuarios = new HashMap<>();
    }

    //metodo para verificar si el usuario ya esta registrado
    public boolean verificadorUsuario(String nombre){
        if(usuarios.containsKey(nombre.toUpperCase())){
            return true;
        }
        return false;
    }

    //metodo para guardar un usuario
    public Usuario saveUsuario(Usuario usuario){
        usuarios.put(usuario.getNombre().toUpperCase(), usuario);
        return usuario;
    }

    //metodo para ver todos los usuarios
    public List<Usuario> findAllUsuarios(){
        return new ArrayList<>(usuarios.values());
    }

    //metodo para eliminar un usuario
    public void deleteUsuarioByName(String nombre){
            usuarios.remove(nombre.toUpperCase());
    }

    //metodo para actualizar el telefono y correo de un usuario
    public void ActualizarUsuario(String nombre, String telefono, String correo){
            Usuario usuario = usuarios.get(nombre.toUpperCase());
            Usuario usuarioNuevo = new Usuario(usuario.getNombre(), usuario.getDireccion(), telefono, correo, usuario.getUser(), usuario.getContraseña(), usuario.getTipo());
            usuarios.put(usuario.getNombre(), usuarioNuevo);
    }

        
}
