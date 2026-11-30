package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import data.Pais;
import data.LectorPaises;
import data.Provincia;
import data.LectorProvincias;

public class Fachada {

    private Grafo grafo;
    private Grafo grafoSeleccionado;
    private Grafo bosqueDeRegiones;
    private ArrayList<Provincia> provincias;
    private ArrayList<ArrayList<String>> regionesObtenidas;
    private LectorPaises paises;
    private LectorProvincias lectorProvincias;

    public Fachada() {
        this.paises = new LectorPaises();
        this.lectorProvincias = new LectorProvincias();
        this.provincias = new ArrayList<>();
        this.regionesObtenidas = new ArrayList<>();
    }

    public ArrayList<Provincia> seleccionarPais(String nombrePais) 
    {
        this.lectorProvincias.generarProvincias(nombrePais);
        this.provincias = this.lectorProvincias.getProvincias();
        this.grafo = new Grafo(this.provincias.size());
        this.grafoSeleccionado = null;
        this.bosqueDeRegiones = null;
        this.regionesObtenidas = new ArrayList<>();
        
        return getProvincias();
    }

    public ArrayList<ArrayList<String>> calcularRegiones(Set<String> nombresProvinciasMarcadas, int cantidadRegiones) 
    {
        Set<Integer> verticesSeleccionados = convertirNombresAIndices(nombresProvinciasMarcadas);

        this.grafoSeleccionado = grafo.subgrafo(verticesSeleccionados);
        this.bosqueDeRegiones = grafoSeleccionado.generarBosqueDeComponentes(cantidadRegiones);

        ArrayList<Set<Integer>> componentesSubgrafo = BFS.obtenerComponentesConexas(this.bosqueDeRegiones);
        ArrayList<Set<Integer>> regionesIndicesOriginales = traducirComponentesAIndicesOriginales(componentesSubgrafo);

        this.regionesObtenidas = convertirIndicesAProvincias(regionesIndicesOriginales);
        return getRegionesObtenidas();
    }

    public ArrayList<Provincia> generarGrafoAleatorioYConfigurar() 
    {
        this.grafo = this.grafo.aleatorio();
        this.grafoSeleccionado = null;
        this.bosqueDeRegiones = null;
        this.regionesObtenidas = new ArrayList<>();

        ArrayList<Provincia> provinciasConectadas = new ArrayList<>();
        for (int k = 0; k < provincias.size(); k++) {
            if (grafo.gradoVertice(k) > 0) {
                provinciasConectadas.add(provincias.get(k));
            }
        }
        return provinciasConectadas;
    }

    public void agregarArista(String provincia1, String provincia2, int peso) 
    {
        int indice1 = obtenerIndiceProvincia(provincia1);
        int indice2 = obtenerIndiceProvincia(provincia2);
        grafo.agregarArista(indice1, indice2, peso);
    }

    public void eliminarArista(String provincia1, String provincia2) 
    {
        int indice1 = obtenerIndiceProvincia(provincia1);
        int indice2 = obtenerIndiceProvincia(provincia2);
        grafo.eliminarArista(indice1, indice2);
    }

    public ArrayList<String> obtenerPaisesDisponibles() 
    {
        return paises.obtenerNombresPaises();
    }

    public double[] obtenerCoordenadasPais(String nombrePais) 
    {
        Pais pais = paises.buscarPais(nombrePais);
        if (pais == null) {
            return null;
        }
        return new double[] { pais.getLatitud(), pais.getLongitud(), pais.getZoom() };
    }

    public boolean hayPaisSeleccionado() 
    {
        return this.provincias != null && !this.provincias.isEmpty() && this.grafo != null;
    }

    public boolean hayRegionesCalculadas() 
    {
        return bosqueDeRegiones != null && regionesObtenidas != null && !regionesObtenidas.isEmpty();
    }

    public ArrayList<Provincia> getProvincias() 
    {
        return new ArrayList<>(this.provincias);
    }

    public ArrayList<ArrayList<String>> getRegionesObtenidas() 
    {
        ArrayList<ArrayList<String>> copia = new ArrayList<>();
        
        for (ArrayList<String> region : this.regionesObtenidas) {
            copia.add(new ArrayList<>(region));
        }
        return copia;
    }

    public ArrayList<String> obtenerProvinciasDesconectadas(ArrayList<String> provinciasSeleccionadas) 
    {
        ArrayList<String> desconectadas = new ArrayList<>();
        ArrayList<Arista> aristasActuales = grafo.obtenerAristas();

        for (String provinciaSeleccionada : provinciasSeleccionadas) {
            if (!estaConectadaEnAristas(provinciaSeleccionada, aristasActuales)) {
                desconectadas.add(provinciaSeleccionada);
            }
        }

        return desconectadas;
    }

    public ArrayList<String[]> obtenerParesAristasDeRegiones() 
    {
        ArrayList<String[]> pares = new ArrayList<>();

        for (Arista arista : bosqueDeRegiones.obtenerAristas()) 
        {
            int indiceOriginalOrigen = grafoSeleccionado.obtenerEtiquetaVertice(arista.getOrigen());
            int indiceOriginalDestino = grafoSeleccionado.obtenerEtiquetaVertice(arista.getDestino());

            String origen = provincias.get(indiceOriginalOrigen).getNombre();
            String destino = provincias.get(indiceOriginalDestino).getNombre();
            pares.add(new String[] { origen, destino });
        }

        return pares;
    }

    public ArrayList<String[]> obtenerParesAristasOriginales() 
    {
        ArrayList<String[]> pares = new ArrayList<>();
        for (Arista arista : grafo.obtenerAristas()) {
            String origen = provincias.get(arista.getOrigen()).getNombre();
            String destino = provincias.get(arista.getDestino()).getNombre();
            pares.add(new String[] { origen, destino });
        }
        return pares;
    }

    public ArrayList<String[]> obtenerAristasConPeso() {
        ArrayList<String[]> resultado = new ArrayList<>();
        for (Arista arista : grafo.obtenerAristas()) {
            String origen = provincias.get(arista.getOrigen()).getNombre();
            String destino = provincias.get(arista.getDestino()).getNombre();
            resultado.add(new String[] { origen, destino, String.valueOf(arista.getPeso()) });
        }
        return resultado;
    }

    private Set<Integer> convertirNombresAIndices(Set<String> nombresProvincias) 
    {
        Set<Integer> indices = new HashSet<>();
        
        nombresProvincias.forEach(nombre -> indices.add(obtenerIndiceProvincia(nombre)));
        
        return indices;
    }

    private int obtenerIndiceProvincia(String nombreProvincia) 
    {
        for (int i = 0; i < provincias.size(); i++) {
            if (provincias.get(i).getNombre().equals(nombreProvincia)) {
                return i;
            }
        }
        throw new IllegalArgumentException("No existe la provincia: " + nombreProvincia);
    }

    private ArrayList<Set<Integer>> traducirComponentesAIndicesOriginales(ArrayList<Set<Integer>> componentesSubgrafo) 
    {
        ArrayList<Set<Integer>> componentesOriginales = new ArrayList<>();

        for (Set<Integer> componente : componentesSubgrafo) 
        {
            Set<Integer> indicesOriginales = new HashSet<>();
            
            for (Integer indice : componente) 
            {
                indicesOriginales.add(grafoSeleccionado.obtenerEtiquetaVertice(indice));
            }
            componentesOriginales.add(indicesOriginales);
        }

        return componentesOriginales;
    }

    private ArrayList<ArrayList<String>> convertirIndicesAProvincias(ArrayList<Set<Integer>> listaDeConjuntosDeIndices) 
    {
        ArrayList<ArrayList<String>> listaDeListasDeProvincias = new ArrayList<>();

        for (Set<Integer> conjuntoIndices : listaDeConjuntosDeIndices) 
        {
            ArrayList<String> listaDeProvincias = new ArrayList<>();
            
            for (Integer indice : conjuntoIndices) 
            {
                listaDeProvincias.add(provincias.get(indice).getNombre());
            }
            listaDeListasDeProvincias.add(listaDeProvincias);
        }

        return listaDeListasDeProvincias;
    }

    private boolean estaConectadaEnAristas(String nombreProvincia, ArrayList<Arista> aristas) 
    {
        for (Arista arista : aristas) 
        {
            String nombreOrigen = provincias.get(arista.getOrigen()).getNombre();
            String nombreDestino = provincias.get(arista.getDestino()).getNombre();

            if (nombreProvincia.equals(nombreOrigen) || nombreProvincia.equals(nombreDestino)) {
                return true;
            }
        }
        return false;
    }
}