package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Grafo {

    private int[][] matrizAdyacenciaDelGrafo;
    private int vertices;
    private ArrayList<Integer> verticesDeSet;
    private Grafo arbolDeRegiones;

    public Grafo() {};
    
    public Grafo(int vertices)
    {
        this.vertices = vertices;
        this.matrizAdyacenciaDelGrafo = new int[vertices][vertices];
        iniciarGrafo();
    }

    public Grafo(Set<Integer> vertices)
    {
        this.vertices = vertices.size();
        this.matrizAdyacenciaDelGrafo = new int[vertices.size()][vertices.size()];
        this.verticesDeSet = new ArrayList<>(vertices);
        iniciarGrafoDeSet();
    }

    private void iniciarGrafo()
    {
        for (int i = 0; i < this.vertices(); i++)
        {
            for (int j = 0; j < this.vertices(); j++)
            {
                if (i == j)
                    matrizAdyacenciaDelGrafo[i][j] = i;
                else
                    matrizAdyacenciaDelGrafo[i][j] = -1;
            }
        }
    }

    private void iniciarGrafoDeSet()
    {
        for (int i = 0; i < this.vertices(); i++)
        {
            for (int j = 0; j < this.vertices(); j++)
            {
                if (i == j)
                    matrizAdyacenciaDelGrafo[i][j] = this.verticesDeSet.get(i);
                else
                    matrizAdyacenciaDelGrafo[i][j] = -1;
            }
        }
    }
    
    public void agregarArista(int i, int j, int peso)
    {
        matrizAdyacenciaDelGrafo[i][j] = matrizAdyacenciaDelGrafo[j][i] = peso;
    }

    public void eliminarArista(int i, int j)
    {
        matrizAdyacenciaDelGrafo[i][j] = matrizAdyacenciaDelGrafo[j][i] = -1;
    }

    public boolean existeArista(int i, int j)
    {
        if(i == j)
            return false;

        return matrizAdyacenciaDelGrafo[i][j] != -1;
    }

    public int vertices()
    {
        return vertices;
    }

    // Construye una estructura de datos que almacena una asociacion entre el vertice original recibido por Set
    // y el indice del grafo
    public Map<Integer, Integer> obtenerReferenciaVerticeIndice()
    {
        Map<Integer, Integer> mapVertices = new HashMap<>();

        for(int k = 0; k < vertices(); k++)
        {
            mapVertices.put(this.verticesDeSet.get(k), k);
        }

        return mapVertices;
    }

    // Imprime la matriz de adyacencia que representa al grafo
    public void imprimirMatrizGrafo()
    {
        for(int fil = 0; fil < matrizAdyacenciaDelGrafo.length; fil++)
        {
            for(int col = 0; col < matrizAdyacenciaDelGrafo.length; col++)
            {
                if(col == matrizAdyacenciaDelGrafo[col].length-1)
                    System.out.print(matrizAdyacenciaDelGrafo[fil][col]);
                else
                    System.out.print(matrizAdyacenciaDelGrafo[fil][col] + ", ");
            }

            System.out.println();
        }
    }

    // Construye Aristas, que obtiene de la matriz, y las guarda en una lista
    public ArrayList<Arista> obtenerAristas()
    {
        ArrayList<Arista> aristas = new ArrayList<Arista>();

        for(int fil = 0; fil < matrizAdyacenciaDelGrafo.length; fil++)
        {
            for(int col = fil + 1; col < matrizAdyacenciaDelGrafo.length; col++)
            {
                if(existeArista(fil, col))
                {
                    Arista arista = new Arista(fil, col, matrizAdyacenciaDelGrafo[fil][col]);
                    aristas.add(arista);
                }
            }
        }

        return aristas;
    }
    
    public Arista obtenerArista(int i, int j)
    {
    	if(!existeArista(i,j)) return null;
    	
    	return new Arista(i, j, matrizAdyacenciaDelGrafo[i][j]);
    }

    // Guarda en un Set los vecinos del vertice consultado
    public Set<Integer> vecinos(int vertice)
    {
        Set<Integer> vecinos = new HashSet<Integer>();

        for(int j = 0; j < this.vertices(); j++)
        {
            if(vertice != j && existeArista(vertice, j))
                vecinos.add(j);
        }

        return vecinos;
    }

    public int gradoVertice(int vertice)
    {
        return vecinos(vertice).size();
    }
     
     /** Construye un nuevo grafo utilizando solamente los vértices
     * que fueron seleccionados.
     * También copia las aristas y sus pesos siempre que
     * ambos extremos pertenezcan al conjunto seleccionado. */
    public Grafo subgrafo(Set<Integer> verticesSeleccionados)
    {
        Grafo subgrafo = new Grafo(verticesSeleccionados);

        // Relacionar valor del vertice con el indice del nuevo subGrafo
        Map<Integer, Integer> referenciaVerticeIndice = subgrafo.obtenerReferenciaVerticeIndice();

        // Recorremos las aristas del grafo original.
        for(Arista arista : this.obtenerAristas())
        {
            int origenOriginal = arista.getOrigen();
            int destinoOriginal = arista.getDestino();

            //La arista solamente pertenece al subgrafo
            //si sus dos extremos fueron seleccionados
            if(verticesSeleccionados.contains(origenOriginal)
                    && verticesSeleccionados.contains(destinoOriginal))
            {
                int origenNuevo = referenciaVerticeIndice.get(origenOriginal);
                int destinoNuevo = referenciaVerticeIndice.get(destinoOriginal);

                subgrafo.agregarArista(origenNuevo, destinoNuevo, arista.getPeso());
            }
        }

        return subgrafo;
    }
    
    // Divide el grafo en k componentes conexas, utiliza el algoritmo de Prim para obtener el AGM
    // Luego utiliza BFS para obtener las componentes
    public ArrayList<Set<Integer>> dividirEnComponentesConexas(int cantidad)
    {
        ArrayList<Set<Integer>> componentes = new ArrayList<>();

        if(cantidad < 1 || cantidad > vertices()) throw new IllegalArgumentException("La cantidad de regiones no es válida");

        // Obtener arbol generador minimo con el algoritmo de prim
        Grafo arbol = AGM.prim(this, 0);

        // Obtener aristas del arbol generado
        ArrayList<Arista> aristaDeArbol = arbol.obtenerAristas();

        // Eliminar las cantidad - 1 aristas mas pesadas
        int k = 0;
        while(k < cantidad - 1)
        {
            Arista aristaDeMayorPeso = aristaDeArbol.get(0);

            for(Arista aristaActual : aristaDeArbol)
            {
                if(aristaActual.getPeso() > aristaDeMayorPeso.getPeso())
                {
                    aristaDeMayorPeso = aristaActual;
                }
            }

            arbol.eliminarArista(aristaDeMayorPeso.getOrigen(), aristaDeMayorPeso.getDestino()
            );

            aristaDeArbol.remove(aristaDeMayorPeso);

            k++;
        }

        // Guardar arbol generado
        this.arbolDeRegiones = arbol;
        
        // Obtener componentes conexas
        ArrayList<Set<Integer>> componentesConexas = BFS.obtenerComponentesConexas(arbol);

        /*
 		Los índices que devuelve BFS pertenecen al subgrafo,
        se convierten a los valores originales que
        estaban guardados en la diagonal.
         */
        for(Set<Integer> conjuntoDeComponentes : componentesConexas)
        {
            Set<Integer> valoresComponentesConexas = new HashSet<>();

            for(Integer valor : conjuntoDeComponentes)
            {
                valoresComponentesConexas.add(matrizAdyacenciaDelGrafo[valor][valor]);
            }

            componentes.add(valoresComponentesConexas);
        }

        return componentes;
    }
    
    public ArrayList<Arista> obtenerAristasDeRegiones()
    {
        ArrayList<Arista> aristasOriginales = new ArrayList<>();

        for(Arista arista : arbolDeRegiones.obtenerAristas())
        {
            int origen = this.matrizAdyacenciaDelGrafo[arista.getOrigen()][arista.getOrigen()];
            int destino = this.matrizAdyacenciaDelGrafo[arista.getDestino()][arista.getDestino()];

            Arista aristaOriginal =
                    new Arista(origen, destino, arista.getPeso());

            aristasOriginales.add(aristaOriginal);
        }

        return aristasOriginales;
    }
    
    public Grafo aleatorio()
	{
		Grafo grafo = new Grafo(vertices);
		Random random = new Random();
		
		while(!BFS.esConexo(grafo))
		{
			for(int i = 0; i < vertices; i++)
				for(int j = i+1; j < vertices; j++) if(random.nextDouble() < 0.001 && !grafo.existeArista(i, j))
					grafo.agregarArista(i, j, random.nextInt(50));
		}
		return grafo;
	}
    
    public Grafo obtenerArbolDeRegiones()
    {
        return this.arbolDeRegiones;
    }
    
    public int[][] getMatrizAdyacenciaDelGrafo()
    {
    	return this.matrizAdyacenciaDelGrafo;
    }
}