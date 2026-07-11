package com.mycompany.llanquihuetourapp.data;

import com.mycompany.llanquihuetourapp.model.Guia;
import com.mycompany.llanquihuetourapp.model.Operador;
import com.mycompany.llanquihuetourapp.model.ServicioTuristico;

import com.mycompany.llanquihuetourapp.model.Registrable;
import java.util.ArrayList;

public class GestorEntidades {

    private ArrayList<Registrable> entidades;

    public GestorEntidades() {

        entidades = new ArrayList<>();

    }

    public void agregarEntidad(Registrable entidad) {

        entidades.add(entidad);

    }

    public void mostrarEntidades() {

        for (Registrable entidad : entidades) {

            if (entidad instanceof Guia) {
                System.out.println("Tipo: Guía");
            } else if (entidad instanceof Operador) {
                System.out.println("Tipo: Operador");
            } else if (entidad instanceof ServicioTuristico) {
                System.out.println("Tipo: Servicio Turístico");
            }

            entidad.mostrarResumen();
            System.out.println("------------------------");
        }
    }
}