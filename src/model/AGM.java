package model;

public class AGM {
	
	public static Grafo prim(Grafo grafo, int inicio) {
		
		if (grafo == null || grafo.vertices() == 0) return null;
		
		Grafo arbol = new Grafo(grafo.vertices());
		boolean[] incorporados = new boolean[grafo.vertices()];
		incorporados[inicio] = true;
		
		// Este ciclo solo cuenta las V-1 aristas que necesita el AGM
		for (int paso = 1; paso < grafo.vertices(); paso++) 
		{
			
			Arista aristaDeMenorPeso = null;
			
			for (int v = 0; v < grafo.vertices(); v++) 
			{
				if (incorporados[v]) 
				{
					for (Integer vecino : grafo.vecinos(v)) 
					{
						if (!incorporados[vecino]) {
							
							Arista aristaActual = grafo.obtenerArista(v, vecino);
							
							if (aristaDeMenorPeso == null || aristaActual.getPeso() < aristaDeMenorPeso.getPeso()) {
								aristaDeMenorPeso = aristaActual;
							}
						}
					}
				}
			}
			 
			if (aristaDeMenorPeso == null) 
			{
				throw new IllegalArgumentException("El grafo no es conexo");
			}
			
			arbol.agregarArista(aristaDeMenorPeso.getOrigen(), aristaDeMenorPeso.getDestino(), aristaDeMenorPeso.getPeso());
			incorporados[aristaDeMenorPeso.getOrigen()] = true;
			incorporados[aristaDeMenorPeso.getDestino()] = true;
		}
		 
		return arbol;
	}
}
