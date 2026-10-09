package model;

import java.util.ArrayList;

public class Provincias {
	
	private ArrayList<Provincia> provincias;
	
	public Provincias()
	{
		this.provincias = new ArrayList<Provincia>();
		//obtenerProvincias(pais);
	}
	
	public void generarProvincias(String pais)
	{
		if(pais.equals("Argentina"))
		{
			provincias.add(new Provincia("Buenos Aires", -36.68, -60.56));
			provincias.add(new Provincia("Catamarca", -27.34, -66.95));
			provincias.add(new Provincia("Chaco", -26.39, -60.77));
			provincias.add(new Provincia("Chubut", -43.79, -68.53));
			provincias.add(new Provincia("Córdoba", -32.14, -63.80));
			provincias.add(new Provincia("Corrientes", -28.77, -57.80));
			provincias.add(new Provincia("Entre Ríos", -32.06, -59.20));
			provincias.add(new Provincia("Formosa", -24.89, -59.93));
			provincias.add(new Provincia("Islas Malvinas", -51.7963, -59.5236));
			provincias.add(new Provincia("Jujuy", -22.70, -66));
			provincias.add(new Provincia("La Pampa", -36.62, -65.45));
			provincias.add(new Provincia("La Rioja", -29.41, -67.18));
			provincias.add(new Provincia("Mendoza", -34.63, -68.58));
			provincias.add(new Provincia("Misiones", -26.88, -54.65));
			provincias.add(new Provincia("Neuquén", -37.95, -69.79));
			provincias.add(new Provincia("Río Negro", -40.41, -67.23));
			provincias.add(new Provincia("Salta", -25.10, -64.81));
			provincias.add(new Provincia("San Juan", -30.87, -68.89));
			provincias.add(new Provincia("San Luis", -33.76, -66.17));
			provincias.add(new Provincia("Santa Cruz", -48.82, -69.96));
			provincias.add(new Provincia("Santa Fe", -30.71, -60.56));
			provincias.add(new Provincia("Santiago del Estero", -27.78, -63.25));
			provincias.add(new Provincia("Tierra del Fuego", -54.31, -67.84));
			provincias.add(new Provincia("Tucumán", -26.95, -65.35));
			
		}
	}

	public ArrayList<Provincia> getProvincias()
	{
		return this.provincias;
	}
}

