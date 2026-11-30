package model;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

public class GrafoTest {

    private Grafo grafo;

    @Before
    public void setUp() 
    {
        grafo = new Grafo(4);
    }

    @Test
    public void testConstructorYCantidadDeVertices() 
    {
        assertEquals(4, grafo.vertices());

        Integer[][] matriz = grafo.getMatrizAdyacenciaDelGrafo();

        assertEquals(4, matriz.length);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                assertNull(matriz[i][j]);
            }
        }
    }

    @Test
    public void testAgregarArista() 
    {
        grafo.agregarArista(0, 1, 5);

        assertTrue(grafo.existeArista(0, 1));
        assertTrue(grafo.existeArista(1, 0));

        assertEquals(Integer.valueOf(5), grafo.getMatrizAdyacenciaDelGrafo()[0][1]);
        assertEquals(Integer.valueOf(5), grafo.getMatrizAdyacenciaDelGrafo()[1][0]);
    }

    @Test
    public void testAgregarAristaConPesoNegativo() 
    {
        grafo.agregarArista(0, 1, -10);

        assertTrue(grafo.existeArista(0, 1));
        assertEquals(Integer.valueOf(-10), grafo.getMatrizAdyacenciaDelGrafo()[0][1]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAgregarLoopLanzaExcepcion() 
    {
        grafo.agregarArista(1, 1, 5);
    }

    @Test
    public void testEliminarArista() 
    {
        grafo.agregarArista(0, 1, 5);

        grafo.eliminarArista(0, 1);

        assertFalse(grafo.existeArista(0, 1));
        assertFalse(grafo.existeArista(1, 0));

        assertNull(grafo.getMatrizAdyacenciaDelGrafo()[0][1]);
        assertNull(grafo.getMatrizAdyacenciaDelGrafo()[1][0]);
    }

    @Test
    public void testExisteArista() {
        grafo.agregarArista(0, 1, 3);

        assertTrue(grafo.existeArista(0, 1));
        assertFalse(grafo.existeArista(0, 2));
        assertFalse(grafo.existeArista(0, 0));
    }

    @Test
    public void testVecinos() 
    {
        grafo.agregarArista(0, 1, 3);
        grafo.agregarArista(0, 2, 7);
        grafo.agregarArista(1, 2, 4);

        Set<Integer> vecinosEsperados = new LinkedHashSet<>();
        vecinosEsperados.add(1);
        vecinosEsperados.add(2);

        assertEquals(vecinosEsperados, grafo.vecinos(0));
    }

    @Test
    public void testVecinosSinAristas() 
    {
        assertTrue(grafo.vecinos(0).isEmpty());
    }

    @Test
    public void testGradoVertice() 
    {
        grafo.agregarArista(0, 1, 3);
        grafo.agregarArista(0, 2, 7);
        grafo.agregarArista(0, 3, 2);

        assertEquals(3, grafo.gradoVertice(0));
        assertEquals(1, grafo.gradoVertice(1));
        assertEquals(1, grafo.gradoVertice(2));
    }

    @Test
    public void testObtenerAristas() 
    {
        grafo.agregarArista(0, 1, 5);
        grafo.agregarArista(0, 2, 8);
        grafo.agregarArista(1, 3, 2);

        ArrayList<Arista> aristas = grafo.obtenerAristas();

        assertEquals(3, aristas.size());

        assertEquals(0, aristas.get(0).getOrigen());
        assertEquals(1, aristas.get(0).getDestino());
        assertEquals(5, aristas.get(0).getPeso());

        assertEquals(0, aristas.get(1).getOrigen());
        assertEquals(2, aristas.get(1).getDestino());
        assertEquals(8, aristas.get(1).getPeso());

        assertEquals(1, aristas.get(2).getOrigen());
        assertEquals(3, aristas.get(2).getDestino());
        assertEquals(2, aristas.get(2).getPeso());
    }

    @Test
    public void testObtenerAristasSinAristas() 
    {
        assertTrue(grafo.obtenerAristas().isEmpty());
    }

    @Test
    public void testConstructorConConjuntoDeVertices() 
    {
        Set<Integer> vertices = new LinkedHashSet<>();
        vertices.add(10);
        vertices.add(20);
        vertices.add(30);

        Grafo grafoConjunto = new Grafo(vertices);

        assertEquals(3, grafoConjunto.vertices());

        Integer[][] matriz = grafoConjunto.getMatrizAdyacenciaDelGrafo();

        assertNull(matriz[0][0]);
        assertNull(matriz[1][1]);
        assertNull(matriz[2][2]);

        assertNull(matriz[0][1]);
        assertNull(matriz[1][2]);
    }

    @Test
    public void testObtenerReferenciaVerticeIndice() 
    {
        Set<Integer> vertices = new LinkedHashSet<>();
        vertices.add(10);
        vertices.add(20);
        vertices.add(30);

        Grafo grafoConjunto = new Grafo(vertices);

        Map<Integer, Integer> referencias =
            grafoConjunto.obtenerReferenciaVerticeIndice();

        assertEquals(Integer.valueOf(0), referencias.get(10));
        assertEquals(Integer.valueOf(1), referencias.get(20));
        assertEquals(Integer.valueOf(2), referencias.get(30));
        assertEquals(3, referencias.size());
    }

    @Test
    public void testSubgrafo() 
    {
        grafo.agregarArista(0, 1, 5);
        grafo.agregarArista(1, 2, 8);
        grafo.agregarArista(2, 3, 4);
        grafo.agregarArista(0, 3, 9);

        Set<Integer> verticesSeleccionados = new LinkedHashSet<>();
        verticesSeleccionados.add(1);
        verticesSeleccionados.add(2);
        verticesSeleccionados.add(3);

        Grafo subgrafo = grafo.subgrafo(verticesSeleccionados);

        assertEquals(3, subgrafo.vertices());

        Integer[][] matriz = subgrafo.getMatrizAdyacenciaDelGrafo();

        // Toda la diagonal debe ser null según el IREP
        assertNull(matriz[0][0]);
        assertNull(matriz[1][1]);
        assertNull(matriz[2][2]);

        assertEquals(Integer.valueOf(8), matriz[0][1]);
        assertEquals(Integer.valueOf(4), matriz[1][2]);
        assertNull(matriz[0][2]);

        assertTrue(subgrafo.existeArista(0, 1));
        assertTrue(subgrafo.existeArista(1, 2));
        assertFalse(subgrafo.existeArista(0, 2));
    }

    @Test
    public void testGenerarBosqueDeComponentesConCantidadInvalida() 
    {
        assertThrows(
            IllegalArgumentException.class,
            () -> grafo.generarBosqueDeComponentes(0)
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> grafo.generarBosqueDeComponentes(5)
        );
    }

    @Test
    public void testGenerarBosqueDeComponentesEliminaAristaMasPesada() 
    {
        grafo.agregarArista(0, 1, 2);
        grafo.agregarArista(1, 2, 10);
        grafo.agregarArista(2, 3, 3);

        Grafo bosque = grafo.generarBosqueDeComponentes(2);

        assertEquals(2, bosque.obtenerAristas().size());
        assertTrue(bosque.existeArista(0, 1));
        assertTrue(bosque.existeArista(2, 3));
        assertFalse(bosque.existeArista(1, 2));
    }

    @Test
    public void testEncapsulamientoMatriz() 
    {
        Integer[][] matrizCopia = grafo.getMatrizAdyacenciaDelGrafo();
        matrizCopia[0][1] = 999;

        assertFalse(grafo.existeArista(0, 1));
    }
}