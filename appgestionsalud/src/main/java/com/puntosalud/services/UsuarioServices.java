package com.puntosalud.services;

import java.util.ArrayList;
import java.util.List;

import com.puntosalud.models.TiposUsuario;
import com.puntosalud.models.Usuario;
import com.puntosalud.repository.UsuarioRepository;

import de.vandermeer.asciitable.AsciiTable;

public class UsuarioServices {
    private final UsuarioRepository repository;
    private String contraseñaSegura = "STEFANY1234";

    public UsuarioServices(){
        this.repository = new UsuarioRepository();
    }

    //metodo para encontrar un usuario
    public void buscarUsuario(String name){
        if(repository.verificadorUsuario(name)){
            System.out.println("el usuario "+name+" si esta registrado");
        }
        else{
            System.out.println("el usuario "+name+" no esta registrado");
        }
    }

    //metodo para guardar un usuario
    public void guadarUsuario(Usuario usuario){
        if(repository.verificadorUsuario(usuario.getNombre())){
            System.out.println("el usuario "+usuario.getNombre()+" ya esta registrado, asi que no se puede volver a registrar");
        }else{
            repository.saveUsuario(usuario);
            System.out.println("el usuario "+usuario.getNombre()+" se registro correctamente");
        }
    }

    //metodo para vet todos los usuario
    public void todosUsuarios(){
        List<Usuario> usuarios = repository.findAllUsuarios();
        if(usuarios.isEmpty()){
            System.out.println("no hay usuarios registrados aun");
        }
        else{
            System.out.println("=======USUARIOS======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "USUARIO");
            table.addRule();
            for(Usuario usu: usuarios){
                table.addRow(usu.getNombre(), usu);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }

    //METODO para obtner todos los usuariios en formato crudo
    public List<Usuario> todosUsuariosFormato(){
        return repository.findAllUsuarios();
    }

    //metodo para eliminar un usuario
    public void eliminarUsuario(String nombre){
        if(repository.verificadorUsuario(nombre)){
            repository.deleteUsuarioByName(nombre);
            System.out.println("el usuario "+nombre+" se elimino exitosamente");
        }else{
            System.out.println("el usuario "+nombre+" no esta registrado aun, asi que no se elimino");
        }
    }

    //metodo para actualizar un usuario
    public void actualizarUsuario(String nombre, String telefono, String correo){
        if(repository.verificadorUsuario(nombre)){
            repository.ActualizarUsuario(nombre, telefono, correo);
            System.out.println("el usuario "+nombre+" se actualizo correctamente");
        }
        else{
            System.out.println("el usuario "+nombre+" no esta registrado aun, asi que no se pudo actualizar");
        }
    }

    //metodo para ver todos los medicos
    public void todosMedicos(){
        TiposUsuario medico = TiposUsuario.MEDICOS;
        List<Usuario> medicos = new ArrayList<>();
        List<Usuario> todosUsurios = repository.findAllUsuarios();
        for(Usuario usu: todosUsurios){
            if(usu.getTipo().equals(medico)){
                medicos.add(usu);
            }
        }
        if(medicos.isEmpty()){
            System.out.println("no hay medicos registrados");
        }else{
            System.out.println("=====MEDICOS======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "MEDICO");
            table.addRule();
            for(Usuario me: medicos){
                table.addRow(me.getNombre(), me);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }


    //metodo para ver todos los enfermeros
    public void todosEnfermeros(){
        TiposUsuario enfermero = TiposUsuario.ENFERMERO;
        List<Usuario> enfermeros = new ArrayList<>();
        List<Usuario> todosUsurios = repository.findAllUsuarios();
        for(Usuario usu: todosUsurios){
            if(usu.getTipo().equals(enfermero)){
                enfermeros.add(usu);
            }
        }
        if(enfermeros.isEmpty()){
            System.out.println("no hay enfermeros registrados");
        }else{
            System.out.println("=====ENFERMEROS======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "ENFERMERO");
            table.addRule();
            for(Usuario me: enfermeros){
                table.addRow(me.getNombre(), me);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }

    //metodo para ver todos los auxiliares
    public void todosAuxiliares(){
        TiposUsuario Auxuliar = TiposUsuario.AUXILIAR;
        List<Usuario> Auxiliares = new ArrayList<>();
        List<Usuario> todosUsurios = repository.findAllUsuarios();
        for(Usuario usu: todosUsurios){
            if(usu.getTipo().equals(Auxuliar)){
                Auxiliares.add(usu);
            }
        }
        if(Auxiliares.isEmpty()){
            System.out.println("no hay auxiliares registrados");
        }else{
            System.out.println("=====AUXILIARES======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "AUXILIAR");
            table.addRule();
            for(Usuario me: Auxiliares){
                table.addRow(me.getNombre(), me);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }

    //metodo para ver todos los lideres
    public void todosLideres(){
        TiposUsuario lider = TiposUsuario.LIDER;
        List<Usuario> lideres = new ArrayList<>();
        List<Usuario> todosUsurios = repository.findAllUsuarios();
        for(Usuario usu: todosUsurios){
            if(usu.getTipo().equals(lider)){
                lideres.add(usu);
            }
        }
        if(lideres.isEmpty()){
            System.out.println("no hay lideres registrados");
        }else{
            System.out.println("=====LIDERES======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "LIDER");
            table.addRule();
            for(Usuario me: lideres){
                table.addRow(me.getNombre(), me);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }

    //metodo para ver todos los coordinadores
    public void todosCoordinadores(){
        TiposUsuario coordinador = TiposUsuario.COOORDINADOR;
        List<Usuario> coordinadores = new ArrayList<>();
        List<Usuario> todosUsurios = repository.findAllUsuarios();
        for(Usuario usu: todosUsurios){
            if(usu.getTipo().equals(coordinador)){
                coordinadores.add(usu);
            }
        }
        if(coordinadores.isEmpty()){
            System.out.println("no hay coordinadores registrados");
        }else{
            System.out.println("=====COORDINADORES======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "COORDINADOR");
            table.addRule();
            for(Usuario me: coordinadores){
                table.addRow(me.getNombre(), me);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }

    //metodo para ver todos los jefes de enfermeros
    public void verTodosEnfermerosJefes(){
        TiposUsuario jefe = TiposUsuario.JEFE_ENFERMEROS;
        List<Usuario> jefes = new ArrayList<>();
        List<Usuario> todosUsurios = repository.findAllUsuarios();
        for(Usuario usu: todosUsurios){
            if(usu.getTipo().equals(jefe)){
                jefes.add(usu);
            }
        }
        if(jefes.isEmpty()){
            System.out.println("no hay jefes de enfermeros registrados");
        }else{
            System.out.println("=====JEFES DE ENFERMEROS======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("NOMBRE", "JEFES");
            table.addRule();
            for(Usuario me: jefes){
                table.addRow(me.getNombre(), me);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }

    //METODO PARA VERIFICAR CONTRASEÑA
    public boolean verificarContraseña(String contraseña){
        if(this.contraseñaSegura.equals(contraseña)){
            return true;
        }
        return false;
    }



}
