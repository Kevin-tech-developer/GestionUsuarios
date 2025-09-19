package com.puntosalud.models;

public class Usuario {
     private String nombre;
     private String direccion;
     private String telefono;
     private String correo;
     private String user;
     private String contraseña;
     private TiposUsuario tipo;

     public Usuario(String nombre, String direccion, String telefono, String correo, String user, String contraseña,
            TiposUsuario tipo) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.user = user;
        this.contraseña = contraseña;
        this.tipo = tipo;
     }

     public String getNombre() {
         return nombre;
     }

     public void setNombre(String nombre) {
         this.nombre = nombre;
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

     public String getCorreo() {
         return correo;
     }

     public void setCorreo(String correo) {
         this.correo = correo;
     }

     public String getUser() {
         return user;
     }

     public void setUser(String user) {
         this.user = user;
     }

     public String getContraseña() {
         return contraseña;
     }

     public void setContraseña(String contraseña) {
         this.contraseña = contraseña;
     }

     public TiposUsuario getTipo() {
         return tipo;
     }

     public void setTipo(TiposUsuario tipo) {
         this.tipo = tipo;
     }

     @Override
     public String toString() {
        return "Usuario [nombre=" + nombre + ", direccion=" + direccion + ", telefono=" + telefono + ", correo="
                + correo + ", user=" + user + ", contraseña=" + contraseña + ", tipo=" + tipo + "]";
     }

     

     

     

}
