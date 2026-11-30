package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Grafo {

    /*
     * IREP (Invariante de Representación):
     * - matrizAdyacenciaDelGrafo es una matriz cuadrada de dimensión vertices x vertices.
     * - Es simétrica: matrizAdyacenciaDelGrafo[i][j] equivale a matrizAdyacenciaDelGrafo[j][i].
     * - La ausencia de arista entre i y j se representa con null.
     * - No se admiten loops: para todo i, matrizAdyacenciaDelGrafo[i][i] == null.
     */
    private Integer[][] matrizAdyacenciaDelGrafo;
    private int vertices;
    private ArrayList<Integer> verticesDeSet;

    public Grafo() {}

    public Grafo(int vertices)
    {
        this.vertices = vertices;
        this.matrizAdyacenciaDelGrafo = new Integer[vertices][vertices];
        iniciarGrafo();
    }

    public Grafo(Set<Integer> vertices)
    {
        this.vertices = vertices.size();
        this.matrizAdyacenciaDelGrafo = new Integer[vertices.size()][vertices.size()];
        this.verticesDeSet = new ArrayList<>(vertices);
        iniciarGrafo();
    }

    // --- Operaciones de alto nivel sobre el grafo ---

    public Grafo generarBosqueDeComponentes(int cantidadComponentes)
    {
        if (cantidadComponentes < 1 || cantidadComponentes > vertices())
            throw new IllegalArgumentException("La cantidad de componentes no es válida");

        Grafo bosque = AGM.prim(this, 0);
        ArrayList<Arista> aristasDelBosque = bosque.obtenerAristas();

        for (int k = 0; k < cantidadComponentes - 1; k++)
        {
            Arista aristaMasPesada = buscarAristaDeMayorPeso(aristasDelBosque);
            bosque.eliminarArista(aristaMasPesada.getOrigen(), aristaMasPesada.getDestino());
            aristasDelBosque.remove(aristaMasPesada);
        }

        return bosque;
    }

    public Grafo subgrafo(Set<Integer> verticesSeleccionados)
    {
        Grafo subgrafo = new Grafo(verticesSeleccionados);
        Map<Integer, Integer> referenciaVerticeIndice = subgrafo.obtenerReferenciaVerticeIndice();

        for (Arista arista : this.obtenerAristas())
        {
            int origenOriginal = arista.getOrigen();
            int destinoOriginal = arista.getDestino();

            if (verticesSeleccionados.contains(origenOriginal)
                    && verticesSeleccionados.contains(destinoOriginal))
            {
                int origenNuevo = referenciaVerticeIndice.get(origenOriginal);
                int destinoNuevo = referenciaVerticeIndice.get(destinoOriginal);

                subgrafo.agregarArista(origenNuevo, destinoNuevo, arista.getPeso());
            }
        }

        return subgrafo;
    }

    public Grafo aleatorio()
    {
        Grafo grafo = new Grafo(vertices);
        Random random = new Random();

        while (!BFS.esConexo(grafo))
        {
            for (int i = 0; i < vertices; i++)
                for (int j = i + 1; j < vertices; j++)
                    if (random.nextDouble() < 0.001 && !grafo.existeArista(i, j))
                        grafo.agregarArista(i, j, random.nextInt(50));
        }
        return grafo;
    }

    // --- Consultas estructurales y mapeo de vértices ---

    public ArrayList<Arista> obtenerAristas()
    {
        ArrayList<Arista> aristas = new ArrayList<>();

        for (int fil = 0; fil < matrizAdyacenciaDelGrafo.length; fil++)
        {
            for (int col = fil + 1; col < matrizAdyacenciaDelGrafo.length; col++)
            {
                if (existeArista(fil, col))
                {
                    aristas.add(new Arista(fil, col, matrizAdyacenciaDelGrafo[fil][col]));
                }
            }
        }

        return aristas;
    }

    public Arista generarArista(int i, int j)
    {
        if (!existeArista(i, j))
            return null;

        return new Arista(i, j, matrizAdyacenciaDelGrafo[i][j]);
    }

    public Set<Integer> vecinos(int vertice)
    {
        Set<Integer> vecinos = new HashSet<>();

        for (int j = 0; j < this.vertices(); j++)
        {
            if (vertice != j && existeArista(vertice, j))
                vecinos.add(j);
        }

        return vecinos;
    }

    public int gradoVertice(int vertice)
    {
        return vecinos(vertice).size();
    }

    public Map<Integer, Integer> obtenerReferenciaVerticeIndice()
    {
        Map<Integer, Integer> mapVertices = new HashMap<>();

        for (int k = 0; k < vertices(); k++)
        {
            mapVertices.put(this.verticesDeSet.get(k), k);
        }

        return mapVertices;
    }

    public int obtenerEtiquetaVertice(int indice)
    {
        if (this.verticesDeSet != null)
        {
            return this.verticesDeSet.get(indice);
        }
        return indice;
    }

    // --- Operaciones primitivas sobre aristas y matriz ---

    public void agregarArista(int i, int j, int peso)
    {
        if (i == j)
            throw new IllegalArgumentException("No se permiten loops en el grafo");

        matrizAdyacenciaDelGrafo[i][j] = matrizAdyacenciaDelGrafo[j][i] = peso;
    }

    public void eliminarArista(int i, int j)
    {
        matrizAdyacenciaDelGrafo[i][j] = matrizAdyacenciaDelGrafo[j][i] = null;
    }

    public boolean existeArista(int i, int j)
    {
        if (i == j)
            return false;

        return matrizAdyacenciaDelGrafo[i][j] != null;
    }

    public int vertices()
    {
        return vertices;
    }

    public Integer[][] getMatrizAdyacenciaDelGrafo()
    {
        Integer[][] copia = new Integer[this.vertices][this.vertices];
        for (int i = 0; i < this.vertices; i++)
        {
            copia[i] = Arrays.copyOf(this.matrizAdyacenciaDelGrafo[i], this.vertices);
        }
        return copia;
    }

    // --- Métodos auxiliares privados ---

    private void iniciarGrafo()
    {
        for (int i = 0; i < this.vertices(); i++)
        {
            for (int j = 0; j < this.vertices(); j++)
            {
                matrizAdyacenciaDelGrafo[i][j] = null;
            }
        }
    }

    private Arista buscarAristaDeMayorPeso(ArrayList<Arista> aristas)
    {
        Arista aristaMasPesada = aristas.get(0);

        for (Arista actual : aristas)
        {
            if (actual.getPeso() > aristaMasPesada.getPeso())
            {
                aristaMasPesada = actual;
            }
        }

        return aristaMasPesada;
    }
}