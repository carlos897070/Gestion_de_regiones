package model;

import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Set;
import org.junit.Test;

public class BFSTest {

	@Test
    public void testEsConexoConGrafoConectado() 
	{
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        grafo.agregarArista(1, 2, 1);
        grafo.agregarArista(2, 3, 1);

        assertTrue(BFS.esConexo(grafo));
    }

    @Test
    public void testEsConexoConGrafoDesconectado() 
    {
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);

        assertFalse(BFS.esConexo(grafo));
    }

    @Test
    public void testAlcanzables() 
    {
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        grafo.agregarArista(1, 2, 1);

        Set<Integer> alcanzables = BFS.alcanzables(grafo, 0);

        assertEquals(3, alcanzables.size());
        assertTrue(alcanzables.contains(0));
        assertTrue(alcanzables.contains(1));
        assertTrue(alcanzables.contains(2));
        assertFalse(alcanzables.contains(3));
    }

    @Test
    public void testObtenerComponentesConexas() 
    {
        Grafo grafo = new Grafo(4);
        grafo.agregarArista(0, 1, 1);
        grafo.agregarArista(2, 3, 1);

        ArrayList<Set<Integer>> componentes =
                BFS.obtenerComponentesConexas(grafo);

        assertEquals(2, componentes.size());
        assertTrue(componentes.contains(Set.of(0, 1)));
        assertTrue(componentes.contains(Set.of(2, 3)));
    }

    @Test
    public void testObtenerComponentesConexasGrafoVacio() 
    {
        Grafo grafo = new Grafo(0);

        assertTrue(BFS.obtenerComponentesConexas(grafo).isEmpty());
        assertTrue(BFS.esConexo(grafo));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEsConexoConGrafoNulo() 
    {
        BFS.esConexo(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testObtenerComponentesConexasConGrafoNulo() 
    {
        BFS.obtenerComponentesConexas(null);
    }
}