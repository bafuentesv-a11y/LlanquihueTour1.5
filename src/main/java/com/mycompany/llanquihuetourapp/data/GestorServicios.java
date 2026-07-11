package com.mycompany.llanquihuetourapp.data;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.llanquihuetourapp.model.ServicioTuristico;
import com.mycompany.llanquihuetourapp.model.RutaGastronomica;
import com.mycompany.llanquihuetourapp.model.PaseoLacustre;
import com.mycompany.llanquihuetourapp.model.ExcursionCultural;

public class GestorServicios {

    private List<ServicioTuristico> servicios;

    public GestorServicios() {

        servicios = new ArrayList<>();

        servicios.add(new RutaGastronomica(
                "Sabores del Sur",
                35000,
                4,
                5));

        servicios.add(new PaseoLacustre(
                "Lago Llanquihue",
                28000,
                3,
                "Catamarán"));

        servicios.add(new ExcursionCultural(
                "Puerto Varas Histórico",
                25000,
                2,
                "Museo Pablo Fierro"));

        servicios.add(new RutaGastronomica(
                "Ruta del Salmón",
                42000,
                5,
                7));

        servicios.add(new PaseoLacustre(
                "Frutillar Navegable",
                30000,
                4,
                "Lancha"));
    }

    public List<ServicioTuristico> getServicios() {
        return servicios;
    }
}