package com.puntosalud.models;


public class Pacientes {
    private String nombre;
    private int edad;
    private String fechaNacimiento;
    private String direccion;
    private String telefono;
    private RH RH;
    public Pacientes(String nombre, int edad, String fechaNacimiento, String direccion, String telefono,
            RH RH) {
        this.nombre = nombre;
        this.edad = edad;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.RH = RH;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public RH getRH() {
        return RH;
    }
    public void setRH(RH rH) {
        RH = rH;
    }
    @Override
    public String toString() {
        return "Pacientes [nombre=" + nombre + ", edad=" + edad + ", fechaNacimiento=" + fechaNacimiento
                + ", direccion=" + direccion + ", telefono=" + telefono + ", RH=" + RH + "]";
    }

    



    
}
