package com.mycompany.llanquihuetourapp.ui;

import javax.swing.JOptionPane;

import com.mycompany.llanquihuetourapp.data.GestorEntidades;
import com.mycompany.llanquihuetourapp.model.Guia;
import com.mycompany.llanquihuetourapp.model.Operador;

public class VentanaPrincipal {
    public void iniciar() {

    GestorEntidades gestor = new GestorEntidades();

    String nombreGuia = JOptionPane.showInputDialog("Ingrese el nombre del guía:");
    String idioma = JOptionPane.showInputDialog("Ingrese el idioma:");
    int experiencia = Integer.parseInt(
            JOptionPane.showInputDialog("Ingrese los años de experiencia:")
    );

    Guia guia = new Guia(nombreGuia, idioma, experiencia);

    String nombreOperador = JOptionPane.showInputDialog("Ingrese el nombre del operador:");
    String telefono = JOptionPane.showInputDialog("Ingrese el teléfono:");

    Operador operador = new Operador(nombreOperador, telefono);

    gestor.agregarEntidad(guia);
    gestor.agregarEntidad(operador);

    String resumen =
        "RESUMEN DE REGISTRO\n\n"
        + "Guía:\n"
        + "Nombre: " + nombreGuia + "\n"
        + "Idioma: " + idioma + "\n"
        + "Experiencia: " + experiencia + " años\n\n"
        + "Operador:\n"
        + "Nombre: " + nombreOperador + "\n"
        + "Teléfono: " + telefono;

JOptionPane.showMessageDialog(
        null,
        resumen,
        "Resumen del registro",
        JOptionPane.INFORMATION_MESSAGE);

    gestor.mostrarEntidades();

    }
}