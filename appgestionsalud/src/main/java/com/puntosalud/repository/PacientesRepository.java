package com.puntosalud.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.puntosalud.models.Pacientes;

public class PacientesRepository {
    private Map<String, Pacientes> pacientes;
    private Map<String, String> encuestas;

    public PacientesRepository(){
        this.pacientes = new HashMap<>();
        this.encuestas = new HashMap<>();
    }

    //metodo para verificar si un paciente si esta registrado
    public boolean verificadorPaciente(String nombre){
        if(pacientes.containsKey(nombre.toUpperCase())){
            return true;
        }
        return false;
    }

    //metodo para agregar paciente
    public Pacientes savePaciente(Pacientes paciente){
        pacientes.put(paciente.getNombre().toUpperCase(), paciente);
        return paciente;
    }

    //metodo para ver todos los pacientes
    public List<Pacientes> findAllPacientes(){
        return new ArrayList<>(pacientes.values());
    }

    //metodo para actualizar direccion y telefono de un paciente
    public void actualizarPaciente(String nombre, String direccion, String telefono){
            Pacientes paciente = pacientes.get(nombre.toUpperCase());
            Pacientes nuevoPaciente = new Pacientes(paciente.getNombre(), paciente.getEdad(), paciente.getFechaNacimiento(), direccion, telefono, paciente.getRH());
            pacientes.put(nuevoPaciente.getNombre(), nuevoPaciente);
            
    }

    //metodo para agregar encuesta
    public void saveEncuentas(String nombre,String encuesta){
        encuestas.put(nombre, encuesta);
    }

    //metodo para ver las encuestas
    public List<String> verEncuestas(){
        return new ArrayList<>(encuestas.values());
    }


}
