package model;

import static org.junit.Assert.*;
import org.junit.Test;

public class AGMTest {

    @Test
    public void testPrimGrafoConexo() {
        // Creamos un grafo conexo de 4 vertices
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        grafo.agregarArista(1, 2, 2);
        grafo.agregarArista(2, 3, 3);
        grafo.agregarArista(0, 3, 4);

        Grafo arbol = AGM.prim(grafo, 0);

        // Verificamos que el arbol no sea nulo y tenga la cantidad correcta de vertices
        assertNotNull(arbol);
        assertEquals(4, arbol.vertices());

        // Verificamos que se hayan seleccionado las aristas de menor peso del AGM
        assertTrue(arbol.existeArista(0, 1));
        assertTrue(arbol.existeArista(1, 2));
        assertTrue(arbol.existeArista(2, 3));
        
        // La arista (0,3) de peso 4 no deberia formar parte del AGM ya que formaria un ciclo o es mas costosa
        assertFalse(arbol.existeArista(0, 3));
    }

    @Test
    public void testPrimGrafoNoConexoLanzaExcepcion() {
        // Creamos un grafo de 4 vertices pero desconectado (por ejemplo, el vertice 3 queda aislado)
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        grafo.agregarArista(1, 2, 2);

        assertThrows(
            IllegalArgumentException.class,() -> AGM.prim(grafo, 0)
        );
    }

    @Test
    public void testPrimGrafoVacioRetornaNulo() {
        Grafo grafo = new Grafo(0);
        
        Grafo arbol = AGM.prim(grafo, 0);
        
        assertNull(arbol);
    }
}