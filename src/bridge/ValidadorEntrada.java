package bridge;

import java.util.ArrayList;
import model.Fachada;

public class ValidadorEntrada {

    public static void validarPaisSeleccionado(String pais) {
        if (pais == null || pais.equals("Seleccione un país")) {
            throw new IllegalArgumentException("Ingrese un país para comenzar.");
        }
    }

    public static void validarPaisActivo(Fachada fachada) {
        if (fachada == null || !fachada.hayPaisSeleccionado()) {
            throw new IllegalArgumentException("Ingrese un país para comenzar.");
        }
    }

    public static void validarSeleccionProvincias(Fachada fachada, ArrayList<String> seleccionadas) {
        validarPaisActivo(fachada);

        if (seleccionadas == null || seleccionadas.isEmpty()) {
            throw new IllegalArgumentException("Seleccione al menos una provincia.");
        }
    }

    public static void validarParDeProvincias(ArrayList<String> seleccionadas) {
        if (seleccionadas == null || seleccionadas.size() != 2) {
            throw new IllegalArgumentException("Debe seleccionar exactamente dos provincias.");
        }
    }

    public static int validarYParsearPeso(ArrayList<String> seleccionadas, String textoPeso) {
        validarParDeProvincias(seleccionadas);

        if (textoPeso == null || textoPeso.trim().isEmpty()) {
            throw new IllegalArgumentException("No se ingresó el peso de la arista.");
        }

        try {
            return Integer.parseInt(textoPeso.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El peso debe ser un número entero.");
        }
    }

    public static int validarYParsearCantidadRegiones(String textoCantidad, int cantidadMarcadores) {
        if (textoCantidad == null || textoCantidad.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe ingresar la cantidad de regiones.");
        }

        if (cantidadMarcadores == 0) {
            throw new IllegalArgumentException("Debe marcar al menos una provincia en el mapa.");
        }

        try {
            return Integer.parseInt(textoCantidad.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La cantidad de regiones debe ser un número entero.");
        }
    }

    public static void validarRegionesCalculadas(Fachada fachada) {
        if (fachada == null || !fachada.hayRegionesCalculadas()) {
            throw new IllegalArgumentException("Primero debe calcular las regiones.");
        }
    }
}