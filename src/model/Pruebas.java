package model;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Pruebas {
	
	public static void main(String[] pruebas)
	{
		
		//Grafo cuyo numero de vertices ingresados coincide con los indices
		Grafo g1 = new Grafo(8);
		
		g1.agregarArista(0, 1, 11);
		g1.agregarArista(0, 2, 6);
		g1.agregarArista(1, 4, 7);
		g1.agregarArista(1, 2, 8);
		g1.agregarArista(2, 3, 1);
		g1.agregarArista(3, 4, 4);
		g1.agregarArista(3, 6, 3);
		g1.agregarArista(4, 5, 5);
		g1.agregarArista(5, 7, 9);
		g1.agregarArista(6, 7, 7);
		
		//Grafo que recibe un set cuyos vertices tienen valor distintos a los indices
		Set<Integer> vertices = new LinkedHashSet<>();
		vertices.add(6);
		vertices.add(2);
		vertices.add(4);
		vertices.add(3);
		vertices.add(8);
		vertices.add(33);
		vertices.add(15);
		vertices.add(9);
		
		Grafo g2 = new Grafo(vertices);
		
		g2.agregarArista(0, 1, 14);
		g2.agregarArista(0, 2, 6);
		g2.agregarArista(1, 4, 13);
		g2.agregarArista(1, 2, 8);
		g2.agregarArista(2, 3, 1);
		g2.agregarArista(3, 4, 14);
		g2.agregarArista(3, 6, 3);
		g2.agregarArista(4, 5, 10);
		g2.agregarArista(5, 7, 9);
		g2.agregarArista(6, 7, 17);
		
		
		
		// Grafo que recibe un arreglo de String cada indice del arreglo que recibe se corresponde con los indices de la diagonal de la matriz
		String[] provincias = {"Buenos Aires", "Cordoba", "Formosa", "Corrientes", "Jujuy"};
		
		
		
		g1.imprimirMatrizGrafo();
		System.out.println();
		
		g2.imprimirMatrizGrafo();
		System.out.println();
		
		Grafo arbol = AGM.prim(g1, 0);
		arbol.imprimirMatrizGrafo();
		System.out.println(BFS.esConexo(arbol));
		System.out.println();
		arbol.imprimirMatrizGrafo();
		System.out.println(BFS.esConexo(arbol));
		
		System.out.println(g2.dividirEnComponentesConexas(2));
		System.out.println(vertices);
		
	}

}
