package com.puntosalud.controller;

import java.util.List;

import com.puntosalud.models.Pacientes;
import com.puntosalud.models.Usuario;
import com.puntosalud.services.PacientesServices;
import com.puntosalud.services.UsuarioServices;

public class appController {
    private PacientesServices pacientesService;
    private UsuarioServices usuarioServices;

    public appController(){
        this.pacientesService = new PacientesServices();
        this.usuarioServices = new UsuarioServices();
    }

    //metodo buscar pacinetes
    public void buscarPaciente(String name){
        pacientesService.buscarPaciente(name);
    }

    //metodo guardar paciente
    public void guardarPaciente(Pacientes paciente){
        pacientesService.guardarPaciente(paciente);
    }

    //metodo actualizar paciente
    public void actualizarPaciente(String nombre, String direccion, String telefono){
        pacientesService.actualizarPaciente(nombre, direccion, telefono);
    }

    //metodo guardar encuesta
    public void guardarEncuesta(String nombre, String encuesta){
        pacientesService.guadarEncuesta(nombre, encuesta);
    }

    //metodo vet todos los pacientes
    public void todosPacientes(){
        pacientesService.todosPacientes();
    }

    //metodo para ver todas las encuestas
    public void todasLasEncuestas(){
        pacientesService.todasLasEncuestas();
    }

    //metodo para buscar usuario
    public void buscarUsuario(String nombre){
        usuarioServices.buscarUsuario(nombre);
    }

    //metodo para guardar un usuario
    public void guardarUsuario(Usuario usuario){
        usuarioServices.guadarUsuario(usuario);
    }

    //metodo para actualizar un usuario
    public void actualizarUsuario(String nombre, String telefono, String correo){
        usuarioServices.actualizarUsuario(nombre, telefono, correo);
    }

    //metodo para ver todos los usuarios
    public void todoslosUsuarios(){
        usuarioServices.todosUsuarios();
    }

    //metodo para eliminar un usuario
    public void eliminarUsuario(String nombre){
        usuarioServices.eliminarUsuario(nombre);
    }

    //metodo para ver todos los medicos
    public void todosMedicos(){
        usuarioServices.todosMedicos();
    }

    //METODO para ver todos los enfermeros
    public void todosEnfermeros(){
        usuarioServices.todosEnfermeros();
    }

    //metodo para ver todos los auxiliares
    public void todosAuxiliares(){
        usuarioServices.todosAuxiliares();
    }

    //metodo para ver todos los lideres
    public void todosLideres(){
        usuarioServices.todosLideres();
    }

    //metodo para ver todos los coordinadores
    public void todosCoordinadores(){
        usuarioServices.todosCoordinadores();
    }

    //metodo para ver todos los jefes de enfermeros
    public void todosJefesEnfermeros(){
        usuarioServices.verTodosEnfermerosJefes();
    }

    //metodo verificar contraseña
    public boolean verificarContraseña(String contraseña){
        return usuarioServices.verificarContraseña(contraseña);
    }

    //metodos de todos los usuarios en formato crudo
    public List<Usuario> todUsuariosCrudo(){
        return usuarioServices.todosUsuariosFormato();
    }
}
