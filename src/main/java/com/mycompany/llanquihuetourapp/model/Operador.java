package com.mycompany.llanquihuetourapp.model;

public class Operador implements Registrable {

    private String nombre;
    private String telefono;

    public Operador() {
    }

    public Operador(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

   @Override
public void mostrarResumen() {

    System.out.println("=== OPERADOR ===");
    System.out.println("Nombre: " + nombre);
    System.out.println("Teléfono: " + telefono);

}
}