package model;

import java.util.ArrayList;
import data.Provincia;

public class FachadaRegiones {

    private Grafo grafo;
    private ArrayList<Provincia> provincias;

    public void configurar(Grafo grafo, ArrayList<Provincia> provincias) {
        this.grafo = grafo;
        this.provincias = provincias;
    }

    private int obtenerIndiceProvincia(String nombreProvincia) {

        for (int i = 0; i < provincias.size(); i++) {

            if (provincias.get(i).getNombre().equals(nombreProvincia)) {
                return i;
            }
        }

        throw new IllegalArgumentException("No existe la provincia: " + nombreProvincia);
    }

    public void agregarArista(String provincia1, String provincia2, int peso) {

        int indice1 = obtenerIndiceProvincia(provincia1);
        int indice2 = obtenerIndiceProvincia(provincia2);

        grafo.agregarArista(indice1, indice2, peso);
    }

    public void eliminarArista(String provincia1, String provincia2) {

        int indice1 = obtenerIndiceProvincia(provincia1);
        int indice2 = obtenerIndiceProvincia(provincia2);

        grafo.eliminarArista(indice1, indice2);
    }
}