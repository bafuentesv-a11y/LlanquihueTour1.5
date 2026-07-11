package com.mycompany.llanquihuetourapp.model;

public class ExcursionCultural extends ServicioTuristico {

    private String lugarHistorico;
    private final String museo;

    public ExcursionCultural(String nombre,
                         int precio,
                         int duracionHoras,
                         String museo) {

    super(nombre, precio, duracionHoras);
    this.museo = museo;
}

    @Override
public void mostrarInformacion() {

    System.out.println("=== Excursión Cultural ===");
    System.out.println("Nombre: " + getNombre());
    System.out.println("Precio: $" + getPrecio());
    System.out.println("Duración: " + getDuracion());
    System.out.println("Visita a museos y patrimonio local.");
}
}