package com.mycompany.llanquihuetourapp.model;

public class PaseoLacustre extends ServicioTuristico {

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre,
                     int precio,
                     int duracionHoras,
                     String tipoEmbarcacion) {

    super(nombre, precio, duracionHoras);
    this.tipoEmbarcacion = tipoEmbarcacion;
}

    @Override
public void mostrarInformacion() {

    System.out.println("=== Paseo Lacustre ===");
    System.out.println("Nombre: " + getNombre());
    System.out.println("Precio: $" + getPrecio());
    System.out.println("Duración: " + getDuracion());
    System.out.println("Recorrido por el lago Llanquihue.");
}
}