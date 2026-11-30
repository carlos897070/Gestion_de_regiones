package bridge;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import data.Provincia;
import model.Fachada;
import view.VistaPrincipal;

public class Presenter {

    private VistaPrincipal vista;
    private Fachada fachada;

    public Presenter(VistaPrincipal vista)
    {
        this.vista = vista;
        this.fachada = new Fachada();
    }

    public Presenter(Object grafoIgnorado, VistaPrincipal vista)
    {
        this(vista);
    }

    public void iniciarApp()
    {
        cargarPaisesEnVista();
        configurarEventosDeBotones();
    }

    private void cargarPaisesEnVista()
    {
        ArrayList<String> nombresPaises = fachada.obtenerPaisesDisponibles();
        vista.getPanelSuperior().cargarPaises(nombresPaises);
    }

    private void configurarEventosDeBotones()
    {
        vista.getPanelSuperior().getBotonSeleccionar().addActionListener(_ -> ejecutar(() -> seleccionarPais()));
        vista.getPanelCentral().getBotonAgregarVertice().addActionListener(_ -> ejecutar(() -> agregarMarcadorEnMapa()));
        vista.getPanelCentral().getBotonQuitarVertice().addActionListener(_ -> ejecutar(() -> eliminarMarcadorDeMapa()));
        vista.getPanelCentral().getBotonAgregarArista().addActionListener(_ -> ejecutar(() -> dibujarAristaEnMapa()));
        vista.getPanelCentral().getBotonEliminarArista().addActionListener(_ -> ejecutar(() -> borrarAristaDeMapa()));
        vista.getPanelCentral().getBotonMostrarNombreProvincia().addActionListener(_ -> mostrarNombreProvincia());
        vista.getPanelCentral().getBotonOcultarNombreProvincia().addActionListener(_ -> ocultarNombreProvincia());
        vista.getPanelInferior().getBotonCalcularRegiones().addActionListener(_ -> ejecutar(() -> calcularRegiones()));
        vista.getPanelInferior().getBotonMostrarEnMapa().addActionListener(_ -> ejecutar(() -> dibujarRegionesEnMapa()));
        vista.getPanelInferior().getBotonGrafoOriginal().addActionListener(_ -> ejecutar(() -> mostrarGrafoOriginal()));
    }

    private void ejecutar(Runnable accion)
    {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            view.DialogoAviso.mostrar(vista.getFrame(), "Aviso", e.getMessage());
        }
    }

    private void seleccionarPais()
    {
        String pais = vista.getPanelSuperior().getPaisSeleccionado();
        ValidadorEntrada.validarPaisSeleccionado(pais);

        ArrayList<Provincia> provinciasDelPais = fachada.seleccionarPais(pais);
        ubicarMapa(pais);
        vista.getPanelCentral().aplicarProvincias(provinciasDelPais);
        actualizarPanelRegiones();
        vaciarCamposDeTexto();
        vista.getPanelCentral().limpiarAristas();
    }

    private void ubicarMapa(String nombrePais)
    {
        double[] coords = fachada.obtenerCoordenadasPais(nombrePais);
        if (coords != null)
        {
            vista.getPanelMapa().centrarMapaEnCoordenadas(coords[0], coords[1], (int) coords[2]);
        }
    }

    private void agregarMarcadorEnMapa()
    {
        ArrayList<String> seleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();
        ValidadorEntrada.validarSeleccionProvincias(fachada, seleccionadas);

        fachada.getProvincias().stream()
                .filter(provincia -> seleccionadas.contains(provincia.getNombre()))
                .forEach(provincia -> vista.getPanelMapa().agregarMarcadorEnCoordenada(
                        provincia.getNombre(), provincia.getLatitud(), provincia.getLongitud()));
    }

    private void eliminarMarcadorDeMapa()
    {
        ArrayList<String> seleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();
        ValidadorEntrada.validarSeleccionProvincias(fachada, seleccionadas);

        fachada.obtenerProvinciasDesconectadas(seleccionadas)
                .forEach(p -> vista.getPanelMapa().borrarMarcadorDeProvincia(p));
    }

    private void mostrarNombreProvincia()
    {
        vista.getPanelMapa().dibujarNombreDeProvinciaEnMapa();
    }

    private void ocultarNombreProvincia()
    {
        vista.getPanelMapa().borrarNombreDeProvinciaEnMapa();
    }

    private void dibujarAristaEnMapa()
    {
        ArrayList<String> seleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();
        ValidadorEntrada.validarSeleccionProvincias(fachada, seleccionadas);

        int pesoNumerico = ValidadorEntrada.validarYParsearPeso(
                seleccionadas, vista.getPanelCentral().getPesoSeleccionado());

        String prov1 = seleccionadas.get(0);
        String prov2 = seleccionadas.get(1);

        if (!vista.getPanelMapa().existeMarcadorEnMapa(prov1)
                || !vista.getPanelMapa().existeMarcadorEnMapa(prov2))
        {
            throw new IllegalArgumentException("Ambas provincias deben estar marcadas en el mapa.");
        }

        if (vista.getPanelMapa().existeAristaDibujadaEnMapa(prov1, prov2))
        {
            throw new IllegalArgumentException("Ya existe una arista entre las provincias seleccionadas.");
        }

        fachada.agregarArista(prov1, prov2, pesoNumerico);
        vista.getPanelCentral().aplicarAristasEnScrollPane(prov1, prov2, pesoNumerico);
        vista.getPanelMapa().dibujarLineaEntreDosProvincias(prov1, prov2);
    }

    private void borrarAristaDeMapa()
    {
        ArrayList<String> seleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();
        ValidadorEntrada.validarSeleccionProvincias(fachada, seleccionadas);
        ValidadorEntrada.validarParDeProvincias(seleccionadas);

        String provincia1 = seleccionadas.get(0);
        String provincia2 = seleccionadas.get(1);

        if (!vista.getPanelMapa().existeAristaDibujadaEnMapa(provincia1, provincia2))
        {
            throw new IllegalArgumentException("No existe una arista dibujada entre las provincias seleccionadas.");
        }

        fachada.eliminarArista(provincia1, provincia2);
        vista.getPanelMapa().borrarLineaEntreDosProvincias(provincia1, provincia2);
        vista.getPanelCentral().eliminarNombreDeAristaDeScrollPaneAristas(provincia1, provincia2, 0);
    }

    private void calcularRegiones()
    {
        ValidadorEntrada.validarPaisActivo(fachada);

        Set<String> nombresMarcados = vista.getPanelMapa().obtenerMarcadores().keySet();
        int cantidad = ValidadorEntrada.validarYParsearCantidadRegiones(
                vista.getPanelInferior().obtenerNumeroDeRegionesIngresadas(),
                nombresMarcados.size());

        ArrayList<ArrayList<String>> listaDeListasDeProvincias =
                fachada.calcularRegiones(nombresMarcados, cantidad);

        vista.getPanelInferior().aplicarRegionesObtenidas(listaDeListasDeProvincias);
    }

    private void dibujarRegionesEnMapa()
    {
        ValidadorEntrada.validarPaisActivo(fachada);
        ValidadorEntrada.validarRegionesCalculadas(fachada);

        vista.getPanelMapa().limpiarMapa();

        Set<String> provinciasADibujar = new HashSet<>();
        fachada.getRegionesObtenidas().forEach(provinciasADibujar::addAll);

        dibujarMarcadoresPorNombres(provinciasADibujar);

        fachada.obtenerParesAristasDeRegiones()
                .forEach(par -> vista.getPanelMapa().dibujarLineaEntreDosProvincias(par[0], par[1]));
    }

    private void mostrarGrafoOriginal()
    {
        ValidadorEntrada.validarPaisActivo(fachada);

        Set<String> nombresMarcados = new HashSet<>(vista.getPanelMapa().obtenerMarcadores().keySet());

        vista.getPanelMapa().limpiarMapa();
        dibujarMarcadoresPorNombres(nombresMarcados);

        fachada.obtenerParesAristasOriginales()
                .forEach(par -> vista.getPanelMapa().dibujarLineaEntreDosProvincias(par[0], par[1]));
    }

    private void dibujarMarcadoresPorNombres(Set<String> nombresProvincias)
    {
        fachada.getProvincias().stream()
                .filter(provincia -> nombresProvincias.contains(provincia.getNombre()))
                .forEach(provincia -> vista.getPanelMapa().agregarMarcadorEnCoordenada(
                        provincia.getNombre(),
                        provincia.getLatitud(),
                        provincia.getLongitud()));
    }

    private void actualizarPanelRegiones()
    {
        vista.getPanelInferior().limpiarPanelRegiones();
    }

    private void vaciarCamposDeTexto()
    {
        vista.getPanelCentral().getCampoDeTextoParaPeso().setText("");
        vista.getPanelInferior().getCampoDeTextoCantidad().setText("");
    }
}