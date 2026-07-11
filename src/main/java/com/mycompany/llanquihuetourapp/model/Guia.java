package com.mycompany.llanquihuetourapp.model;

public class Guia implements Registrable {

    private String nombre;
    private String idioma;
    private int experiencia;
    
    public Guia() {
    }
    
    public Guia(String nombre,
            String idioma,
            int experiencia) {

    this.nombre = nombre;
    this.idioma = idioma;
    this.experiencia = experiencia;
}
    
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

   @Override
public void mostrarResumen() {

    System.out.println("=== GUÍA TURÍSTICO ===");
    System.out.println("Nombre: " + nombre);
    System.out.println("Idioma: " + idioma);
    System.out.println("Experiencia: " + experiencia + " años");

}
}