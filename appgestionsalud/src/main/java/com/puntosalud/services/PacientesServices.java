package com.puntosalud.services;

import java.util.List;

import com.puntosalud.models.Pacientes;
import com.puntosalud.repository.PacientesRepository;

import de.vandermeer.asciitable.AsciiTable;

public class PacientesServices {
    
    private final PacientesRepository repository;

    public PacientesServices(){
        this.repository = new PacientesRepository();
    }

    //metodo para buscar un paciente
    public void buscarPaciente(String name){
        if(repository.verificadorPaciente(name)){
            System.out.println("el paciente "+name+" si esta registrado");
        }
        else{
            System.out.println("el paciente no esta registrado");
        }
    }

    //metodo para guardar un paciente
    public void guardarPaciente(Pacientes paciente){
        if(repository.verificadorPaciente(paciente.getNombre())){
            System.out.println("el paciente ya se encuentra registrado, asi que no se puede volver a registrar");
        }else{
            repository.savePaciente(paciente);
            System.out.println("el paciente "+paciente.getNombre()+" se registro exitosamente");
        }
    }

    //metodo para actulizar paciente
    public void actualizarPaciente(String name, String direccion, String telefono){
        if(repository.verificadorPaciente(name)){
            repository.actualizarPaciente(name, direccion, telefono);
            System.out.println("el paciente "+name+" se actualizo correctamente");
        }else{
            System.out.println("el paciente no se encuentra registrado, asi que no se pudo actualizar");
        }
    }

    //metodo para guardar encuesta
    public void guadarEncuesta(String nombre, String encuesta){
        if(repository.verificadorPaciente(nombre)){
            repository.saveEncuentas(nombre, encuesta);
            System.out.println("se registro correctamente la encuesta");
        }
        else{
            System.out.println("el paciente que presento la encuesta no esta registrado");
        }
    }

    //metodo para ver todos los pacientes
    public void todosPacientes(){
        List<Pacientes> pacientes = repository.findAllPacientes();
        if(pacientes.isEmpty()){
            System.out.println("no hay pacientes registrados");
        }
        else{
            System.out.println("======PACIENTES=========");
            AsciiTable table = new AsciiTable(); //se crea la tabla
            table.addRule();// se crea una linea a la tabla
            table.addRow("NOMBRE", "PACIENTE");//se agregan los encabezados a la tabla
            table.addRule(); //se agrega una linea a la tabla
            for(Pacientes pa: pacientes){
                table.addRow(pa.getNombre(), pa); //se agrega los valores a las columnas de la tabla
                table.addRule(); //se agrega una linea a la tabla
            }
            System.out.println(table.render()); //se imprime la tabla
        }
    }

    //metodo para ver las encuestas
    public void todasLasEncuestas(){
        List<String> encuestas = repository.verEncuestas();
        if(encuestas.isEmpty()){
            System.out.println("no hay encuestas aun");
        }else{
            System.out.println("=======ENCUESTAS=======");
            AsciiTable table = new AsciiTable();
            table.addRule();
            table.addRow("ENCUESTAS");
            table.addRule();
            for(String en: encuestas){
                table.addRow(en);
                table.addRule();
            }
            System.out.println(table.render());
        }
    }


}
