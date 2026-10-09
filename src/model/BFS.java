package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class BFS {

    private static ArrayList<Integer> verticesPendientesDeProcesar;
    private static boolean[] verticesVisitados;

    public static boolean esConexo(Grafo g)
    {
        if (g == null)
            throw new IllegalArgumentException("El grafo es null");
        
        if(g.vertices() == 0)
        	return true;

        Set<Integer> alcanzables = alcanzables(g, 0);

        return alcanzables.size() == g.vertices();
    }
    

    // Cantidad de vertices que puedo alcanzar empezando desde el origen
    public static Set<Integer> alcanzables(Grafo g, int origen)
    {
        Set<Integer> alcanzables = new HashSet<>();
        inicializar(g, origen);

        // Mientras haya vértices pendientes de procesar, seguimos recorriendo.
        while (verticesPendientesDeProcesar.size() > 0)
        {
            int verticeActual = verticesPendientesDeProcesar.get(0);
            
            alcanzables.add(verticeActual);

            buscarVecinosDeVerticeProcesadoYAgregarNoVisitados(g, verticeActual);

            verticesPendientesDeProcesar.remove(0);
        }
        
        return alcanzables;
    }

    // "Busca los vecinos del vértice que estoy procesando y agrega los que todavía no fueron visitados."
    private static void buscarVecinosDeVerticeProcesadoYAgregarNoVisitados(Grafo g, int vertice)
    {
        for (int vecino : g.vecinos(vertice))
        {
            if (!verticesVisitados[vecino] && !verticesPendientesDeProcesar.contains(vecino))
            {
                verticesPendientesDeProcesar.add(vecino);
                verticesVisitados[vecino] = true;
            }
        }
    }

    // Inicializar un grafo, la lista de pendientes con el origen y la lista de marcados
    private static void inicializar(Grafo g, int origen)
    {
    	// Inicio una nueva lista de pendientes
        verticesPendientesDeProcesar = new ArrayList<Integer>();

        // Añado a la lista el vertice origen
        verticesPendientesDeProcesar.add(origen);

        // Inicio un nuevo array de booleanos con la cantidad de vertices del grafo
        verticesVisitados = new boolean[g.vertices()];
    }
    
    public static ArrayList<Set<Integer>> obtenerComponentesConexas(Grafo g)
    {
        if (g == null)
            throw new IllegalArgumentException("El grafo es null");

        ArrayList<Set<Integer>> componentes = new ArrayList<Set<Integer>>();

        // Recorremos todos los vértices
        boolean[] visitados = new boolean[g.vertices()];

        for (int v = 0; v < g.vertices(); v++)
        {
            // Si ya pertenece a una componente, no hacemos BFS de nuevo
            if (!visitados[v])
            {
                // BFS desde v
                Set<Integer> componente = alcanzables(g, v);

                // Guardamos esta componente
                componentes.add(componente);

                // Marcamos como visitados todos los vértices
                // que pertenecen a esta componente
                for (int vertice : componente)
                {
                    visitados[vertice] = true;
                }
            }
        }

        return componentes;
    }
    
    public static void main(String[] pruebas)
    {
    	Grafo g = new Grafo(8);
    	g.agregarArista(0, 1, 5);
    	g.agregarArista(0, 2, 4);
    	g.agregarArista(3, 6, 5);
    	g.agregarArista(5, 7, 4);
    	System.out.println(BFS.obtenerComponentesConexas(g));
    	System.out.println(BFS.esConexo(g));
    	
    	
    }
}