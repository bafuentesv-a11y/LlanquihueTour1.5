package com.mycompany.llanquihuetourapp.model;

public class ServicioTuristico implements Registrable {

    private String nombre;
    private int precio;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int precio, int duracionHoras) {
        this.nombre = nombre;
        this.precio = precio;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public int getDuracion() {
        return duracionHoras;
    }

    public void mostrarInformacion() {
        System.out.println("Servicio Turístico");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
    }

    @Override
public void mostrarResumen() {

    System.out.println("Servicio: " + nombre);
    System.out.println("Precio: $" + precio);
    System.out.println("Duración: " + duracionHoras + " horas");

}
}
