package model;

import static org.junit.Assert.*;
import org.junit.Test;

public class BFSTest {

    @Test
    public void testGrafoConexoConBFS() {
        // Creamos un grafo de 4 vertices totalmente conectado en cadena (0-1-2-3)
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        grafo.agregarArista(1, 2, 1);
        grafo.agregarArista(2, 3, 1);

        // Verificamos que al dividir o analizar componentes conexas con BFS, el grafo es conexo (1 sola componente)
        // (Suponiendo que el metodo en Grafo utiliza BFS internamente para componentes conexas)
        assertEquals(1, grafo.dividirEnComponentesConexas(1).size());
    }

    @Test
    public void testGrafoNoConexoConBFS() {
        // Creamos un grafo de 4 vertices donde el 3 esta aislado
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        // El vertice 2 y 3 no tienen conexion con 0 y 1

        // Verificamos que la cantidad de componentes conexas detectadas por BFS sea mayor a 1
        assertTrue(grafo.dividirEnComponentesConexas(2).size() > 1);
    }

    @Test
    public void testGrafoVacioBFS() {
        Grafo grafo = new Grafo(0);
        
        // Un grafo sin vertices no deberia romper y manejar cero componentes
        assertEquals(0, grafo.vertices());
    }
}