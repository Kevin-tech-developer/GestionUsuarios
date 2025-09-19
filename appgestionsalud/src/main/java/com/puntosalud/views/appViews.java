package com.puntosalud.views;

import java.util.List;
import java.util.Scanner;


import com.puntosalud.controller.appController;
import com.puntosalud.models.Pacientes;
import com.puntosalud.models.RH;
import com.puntosalud.models.TiposUsuario;
import com.puntosalud.models.Usuario;

public class appViews {
    private Scanner sc;
    private appController controller;


    public appViews(){
        this.controller = new appController();
        this.sc = new Scanner(System.in);
    }

    //menu para tipos de usuarios
    public TiposUsuario menuTipoUsuarios(){
        System.out.println("=====TIPO USUARIO======");
        System.out.println("1. MEDICO");
        System.out.println("2. ENFERMER@");
        System.out.println("3. AUXILIAR");
        System.out.println("4. Lider");
        System.out.println("5. COORDINADOR");
        System.out.println("6. JEFE DE ENFERMEROS");
        System.out.println("7. volver menu principal");
        System.out.println("digite la opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        if(opcion == 1){
            return TiposUsuario.MEDICOS;
        }
        else if(opcion == 2){
            return TiposUsuario.ENFERMERO;
        }
        else if(opcion == 3){
            return TiposUsuario.AUXILIAR;
        }
        else if(opcion == 4){
            return TiposUsuario.LIDER;
        }
        else if(opcion == 5){
            return TiposUsuario.COOORDINADOR;
        }
        else if(opcion == 6){
            return TiposUsuario.JEFE_ENFERMEROS;
        }
        else if(opcion == 7){
            menuPrincipal();
            //retirno que nunca se da
            return null;
        }
        else{
            System.out.println("opcion invalida digite nuevamente");
            System.out.println("preciona enter para continuar: ");
            sc.nextLine();
            menuTipoUsuarios();
            //retorno que nunca se da
            return null;
        }
    }

    //menu para tipos de RH de Pacientes
    public RH menuTipoRH(){
        System.out.println("=====TIPO RH=====");
        System.out.println("1. A+ ");
        System.out.println("2. A-");
        System.out.println("3. B+");
        System.out.println("4. B-");
        System.out.println("5. O+");
        System.out.println("6. O-");
        System.out.println("7. AB+");
        System.out.println("8. AB-");
        System.out.println("9. volver al menu principal");
        System.out.println("digite la opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        if(opcion == 1){
            return RH.A_positivo;
        }
        else if(opcion == 2){
            return RH.A_negativo;
        }
        else if(opcion == 3){
            return RH.B_positivo;
        }
        else if(opcion == 4){
            return RH.B_negativo;
        }
        else if(opcion == 5){
            return RH.O_positivo;
        }
        else if(opcion == 6){
            return RH.O_negativo;
        }
        else if(opcion == 7){
            return RH.AB_positivo;
        }
        else if(opcion == 8){
            return RH.AB_negativo;
        }
        else if(opcion == 9){
            menuPrincipal();
            return null;
        }
        else{
            System.out.println("opcion invalida, vuelve a digitarla");
            System.out.println("preciona enter para continuar: ");
            sc.nextLine();
            menuTipoRH();
            return null;
        }
    }

    //menu encuesta
    public String menuEncuesta(){
        System.out.println("====MENU ENCUESTA=====");
        System.out.println("1. primera vez a medicina general");
        System.out.println("2. primera vez a odontologia");
        System.out.println("3. primera vez a psicologia");
        System.out.println("4. salir a menu principal");
        System.out.println("digite la opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        if(opcion == 1){
            return "asiste por primera vez a una cita de medicina general";
        }
        else if(opcion == 2){
            return "asiste por primera vez a una cita de odontologia";
        }
        else if(opcion == 3){
            return "asiste por primera vez a una cita de psicologia";
        }
        else if(opcion == 4){
            menuPrincipal();
            return null;
        }
        else{
            System.out.println("opcion invalida, vuelve a digitar la opcion");
            System.out.println("preciona enter para continuar: ");
            sc.nextLine();
            menuEncuesta();
            return null;
        }
    }

    //menu de opciones de pacientes
    public void menuPacientes(){
        int opcion = 0;
        do {
            System.out.println("========MENU PACIENTES======");
            System.out.println("1. crear paciente");
            System.out.println("2. registrar encuesta");
            System.out.println("3. salir a menu principal");
            System.out.println("digite la opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("=====crear paciente======");
                    System.out.println("NOMBRE: ");
                    String nombre = sc.nextLine();
                    System.out.println("EDAD: ");
                    int edad = sc.nextInt();
                    sc.nextLine();
                    System.out.println("FECHA NACIMIENTO: ");
                    String nacimiento = sc.nextLine();
                    System.out.println("DIRECCION RECIDENCIA: ");
                    String direccion = sc.nextLine();
                    System.out.println("TELEFONO: ");
                    String telefono = sc.nextLine();
                    RH rh = menuTipoRH();
                    if(nombre == null || edad<=0 || nacimiento == null || direccion == null || telefono == null || rh == null){
                        System.out.println("datos invalidos, vuelve a digitar todo");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuPacientes();
                    }
                    Pacientes paciente = new Pacientes(nombre, edad, nacimiento, direccion, telefono, rh);
                    controller.guardarPaciente(paciente);
                    System.out.println("da enter para continuar: ");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("====REGISTRAR ENCUESTA=====");
                    System.out.println("Nombre del paciente de la encuesta: ");
                    String nombrepaciente = sc.nextLine();
                    String encuesta = menuEncuesta();
                    if(nombrepaciente == null || encuesta == null){
                        System.out.println("datos vacion o invalidos, vuelve a digitarlos");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuPacientes();
                    }
                    controller.guardarEncuesta(nombrepaciente, encuesta);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 3:
                    menuPrincipal();
                    break;
                default:
                    System.out.println("opcion invalida, elija una opcion del menu");
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
            }
        } while (opcion !=3);
    }

    //menu administrador
    public void menuAdministrador(){
        int opcion = 0;
        do {
            System.out.println("======MENU ADMINISTRADOR=======");
            System.out.println("1. AGREGAR USUARIO");
            System.out.println("2. ELIMINAR USUARIO");
            System.out.println("3. ACTUALIZAR USUARIO");
            System.out.println("4. VER PACIENTES");
            System.out.println("5. VER TODOS LOS USUARIOS");
            System.out.println("6. VER TODOS LOS MEDICOS");
            System.out.println("7. VER TODOS LOS ENFERMEROS");
            System.out.println("8. VER TODOS LOS AUXILIARES");
            System.out.println("9. VER TODOS LOS LIDERES");
            System.out.println("10. VER TODOS LOS COORDINADORES");
            System.out.println("11. VER TODOS LOS JEFES DE ENFERMEROS");
            System.out.println("12. VER TODAS LAS ENCUESTAS");
            System.out.println("13. ACTUALIZAR PACIENTE");
            System.out.println("14. BUSCAR USUARIO");
            System.out.println("15. BUSCAR PACIENTE");
            System.out.println("0. SALIR A MENU PRINCIPAL");
            System.out.println("digite la opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("====AGREGAR USUARIO=====");
                    System.out.println("NOMBRE: ");
                    String nombre = sc.nextLine();
                    System.out.println("DIRECCION DE RESIDENCIA: ");
                    String direccion = sc.nextLine();
                    System.out.println("TELEFONO: ");
                    String telefono = sc.nextLine();
                    System.out.println("CORREO: ");
                    String correo = sc.nextLine();
                    System.out.println("USUARIO DE RECONOCIMIENTO: ");
                    String user = sc.nextLine();
                    System.out.println("CONTRASEÑA DE RECONOCIMIENTO: ");
                    String contraseña = sc.nextLine();
                    TiposUsuario tipo = menuTipoUsuarios();
                    if(nombre == null || direccion == null || telefono == null || correo == null || user == null || contraseña == null){
                        System.out.println("datos vacios o invalidos, vuelve a digitarlos");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuAdministrador();
                    }
                    Usuario usuario = new Usuario(nombre, direccion, telefono, correo, user, contraseña, tipo);
                    controller.guardarUsuario(usuario);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("=====ELIMINAR USUARIO=====");
                    System.out.println("NOMBRE USUARIO A ELIMINAR: ");
                    String nombreEliminar = sc.nextLine();
                    if(nombreEliminar == null){
                        System.out.println("dato vacio, vuelve a digitar");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuAdministrador();
                    }
                    controller.eliminarUsuario(nombreEliminar);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 3:
                    System.out.println("====ACTUALIZAR USUARIO=====");
                    System.out.println("NOMBRE DEL USUARIO A ACTUALIZAR: ");
                    String nombreActualizar = sc.nextLine();
                    System.out.println("NUEVO TELEFONO PARA ACTUALIZAR: ");
                    String telefonoNuevo = sc.nextLine();
                    System.out.println("NUEVO CORREO PARA ACTUALIZAR: ");
                    String correoNuevo = sc.nextLine();
                    if(nombreActualizar == null || telefonoNuevo == null || correoNuevo == null){
                        System.out.println("datos invalidos o vacios, vuelve a diligenciarlos");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuAdministrador();
                    }
                    controller.actualizarUsuario(nombreActualizar, telefonoNuevo, correoNuevo);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 4:
                    controller.todosPacientes();;
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 5: 
                    controller.todoslosUsuarios();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 6:
                    controller.todosMedicos();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 7:
                    controller.todosEnfermeros();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;

                case 8:
                    controller.todosAuxiliares();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 9:
                    controller.todosLideres();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 10:
                    controller.todosCoordinadores();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 11:
                    controller.todosJefesEnfermeros();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 12:
                    controller.todasLasEncuestas();
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 13:
                    System.out.println("====ACTUALIZAR PACIENTE=====");
                    System.out.println("NOMBRE PACIENTE A ACTUALIZAR: ");
                    String nombrePaciente = sc.nextLine();
                    System.out.println("NUEVO TELEFONO PARA ACTUALIZAR: ");
                    String telefonoNuevoPaciente = sc.nextLine();
                    System.out.println("NUEVA DIRECCION PARA ACTUALIZAR: ");
                    String nuevaDireccion = sc.nextLine();
                    if(nombrePaciente == null || telefonoNuevoPaciente == null || nuevaDireccion == null){
                        System.out.println("datos invalidos o vacios, vuelve a digitarlos");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuAdministrador();
                    }
                    controller.actualizarPaciente(nombrePaciente, nuevaDireccion, telefonoNuevoPaciente);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 14:
                    System.out.println("=====BUSCAR USUARIO=====");
                    System.out.println("NOMBRE DEL USUARIO A BUSCAR: ");
                    String nombreUsuarioBus = sc.nextLine();
                    if(nombreUsuarioBus == null){
                        System.out.println("datos invalidos o vacios, vuelve a digitarlos");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuAdministrador();
                    }
                    controller.buscarUsuario(nombreUsuarioBus);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 15:
                    System.out.println("=====BUSCAR PACIENTE=====");
                    System.out.println("NOMBRE PACIENTE A BUSCAR: ");
                    String nombrePacienteBus = sc.nextLine();
                    if(nombrePacienteBus == null){
                        System.out.println("datos invalidos o vacios, vuelve a digitarlos");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuAdministrador();
                    }
                    controller.buscarPaciente(nombrePacienteBus);
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
                case 0:
                    menuPrincipal();
                    break;

                default:
                    System.out.println("opcion invalidad, vuelve a digitarla");
                    break;
            }
        } while (opcion !=0);
        
    }

    public void menuPrincipal(){
        int opcion = 0;
        do {
            System.out.println("======BIENVENIDOS AL MENU PRINCIPAL=======");
            System.out.println("1. OPCIONES DE ADMINISTRADOR");
            System.out.println("2. OPCIONES DE PACIENTES");
            System.out.println("3. SALIR DEL SISTEMA");
            System.out.println("digite la opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.println("====OPCIONES ADMINISTRADOR=====");
                    System.out.println("DIGITE LA CONTRASEÑA PARA CONTINUAR: ");
                    String contraseña = sc.nextLine();
                    if(contraseña == null){
                        System.out.println("dato invalido o vacio, digite la nuevamente");
                        System.out.println("preciona enter para continuar: ");
                        sc.nextLine();
                        menuPrincipal();
                    }
                    else if(controller.verificarContraseña(contraseña)){
                        menuAdministrador();
                    }
                    else if(contraseña !=null){
                        List<Usuario> usuarios = controller.todUsuariosCrudo();
                        for(Usuario usu: usuarios){
                            if(usu.getTipo().equals(TiposUsuario.JEFE_ENFERMEROS) || usu.getTipo().equals(TiposUsuario.LIDER) || usu.getTipo().equals(TiposUsuario.MEDICOS) || usu.getTipo().equals(TiposUsuario.COOORDINADOR)){
                                if(usu.getContraseña().equals(contraseña)){
                                    menuAdministrador();
                                }
                            }
                        }
                    }
                    System.out.println("contraseña incorrecta, o no tienes acceso a estas opciones");
                    break;
                case 2:
                    menuPacientes();
                    break;
                case 3:
                    System.out.println("gracias por usar nuestro sistema");
                    sc.close();
                    return;
                default:
                    System.out.println("opcion invalida, digite una opcion del menu");
                    System.out.println("preciona enter para continuar: ");
                    sc.nextLine();
                    break;
            }
        } while (opcion !=3);
        
    }
}
