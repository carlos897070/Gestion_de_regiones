package model;

public class Provincia {
	
	private String nombre;
	private double latitud;
	private double longitud;
	
	public Provincia(String nombre, double latitud, double longitud)
	{
		this.setNombre(nombre);
		this.getLatitud(latitud);
		this.setLongitud(longitud);
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getLatitud() {
		return latitud;
	}

	public void getLatitud(double latitud) {
		this.latitud = latitud;
	}

	public double getLongitud() {
		return longitud;
	}

	public void setLongitud(double longitud) {
		this.longitud = longitud;
	}

}
