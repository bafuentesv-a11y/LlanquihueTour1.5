package com.mycompany.llanquihuetourapp.model;

public class RutaGastronomica extends ServicioTuristico {

    private int numeroDeParadas;

    public RutaGastronomica(String nombre,
                            int precio,
                            int duracionHoras,
                            int numeroDeParadas) {

        super(nombre, precio, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("=== Ruta Gastronómica ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Precio: $" + getPrecio());
        System.out.println("Duración: " + getDuracion());
        System.out.println("Número de paradas: " + numeroDeParadas);
        System.out.println("Incluye degustación de productos locales.");
    }
}