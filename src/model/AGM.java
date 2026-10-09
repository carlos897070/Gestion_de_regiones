package model;

public class AGM {

	public static Grafo prim(Grafo grafo, int inicio) {
		
		if(grafo.vertices() == 0 || grafo == null) return null;
		
		Grafo arbol = new Grafo(grafo.vertices());
		 
		boolean[] incorporados = new boolean[grafo.vertices()];
		 
		incorporados[inicio] = true;
		 
		for (int i = 1; i < grafo.vertices(); i++) 
		{
			Arista aristaDeMenorPeso = null;
			 
			for (Arista aristaActual : grafo.obtenerAristas()) 
			{
				int origen = aristaActual.getOrigen();
				int destino = aristaActual.getDestino();
				 
				boolean existeIncorporadoYNoIncorporado =
				(incorporados[origen] && !incorporados[destino])
				|| (incorporados[destino] && !incorporados[origen]);
				 
				if (existeIncorporadoYNoIncorporado && (aristaDeMenorPeso == null || aristaActual.getPeso() < aristaDeMenorPeso.getPeso())) 
				{
					aristaDeMenorPeso = aristaActual;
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
