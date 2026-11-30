package view;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JPanel;

import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;
import org.openstreetmap.gui.jmapviewer.MapPolygonImpl;
import org.openstreetmap.gui.jmapviewer.interfaces.MapPolygon;

public class PanelMapa {

	private JPanel principal;
	private JMapViewer mapa;
	private int anchoPrincipal, altoPrincipal;
	private Map<String, MapMarkerDot> marcadores;
	private Map<String, MapPolygon> aristas;
	
	public PanelMapa()
	{
		this.principal = new JPanel();
		this.mapa = new JMapViewer();
		this.anchoPrincipal = 646;
		this.altoPrincipal = 700;
		this.marcadores = new HashMap<>();
		this.aristas = new HashMap<>();
		configurarPanelMapa();
	}
	
	public void configurarPanelMapa()
	{
		getPanelMapa().setLayout(null);
		getPanelMapa().setSize(getAnchoPrincipal(), getAltoPrincipal());
		
		configurarMapa();
		getPanelMapa().add(getMapa());
		
	}
	
	public void configurarMapa()
	{
		mapa.setBounds(0, 0, getAnchoPrincipal(), getAltoPrincipal());
	}
	
	public JPanel getPanelMapa()
	{
		return principal;
	}
	
	public int getAnchoPrincipal()
	{
		return this.anchoPrincipal;
	}
	
	public int getAltoPrincipal()
	{
		return this.altoPrincipal;
	}
	
	public JMapViewer getMapa()
	{
		return mapa;
	}
	
	public Map<String, MapMarkerDot> obtenerMarcadores()
	{
		return marcadores;
	}
	
	public Map<String, MapPolygon> obtenerAristas()
	{
		return aristas;
	}
	
	public String generarClaveParaMapAristas(String s1, String s2)
	{
		if(s1.compareTo(s2) < 0)
	    {
	        return s1 + "-" + s2;
	    }
	    else
	    {
	        return s2 + "-" + s1;
	    }
	}

	public void agregarMarcadorEnCoordenada(String nombreProvincia, double latitud, double longitud) 
	{
		if(marcadores.get(nombreProvincia) == null)
		{
			Coordinate coordenada = new Coordinate(latitud, longitud);
			MapMarkerDot marcador = new MapMarkerDot(coordenada);
			marcador.setBackColor(Color.BLUE);
			marcador.setColor(Color.BLACK);
			
			getMapa().addMapMarker(marcador);
			marcadores.put(nombreProvincia, marcador);
		}
	}
	
	public void borrarMarcadorDeProvincia(String provincia)
	{
		if(!marcadores.containsKey(provincia)) return;
		
		getMapa().removeMapMarker(marcadores.get(provincia));
		marcadores.remove(provincia);
	}
	
	public void dibujarNombreDeProvinciaEnMapa()
	{
		for(String nombre : marcadores.keySet())
		{
			marcadores.get(nombre).setName(nombre);
		}
		getMapa().repaint();
	}
	
	public void borrarNombreDeProvinciaEnMapa()
	{
		for(String nombre : marcadores.keySet())
		{
			marcadores.get(nombre).setName("");
		}
		getMapa().repaint();
	}

	public void dibujarLineaEntreDosProvincias(String provincia1, String provincia2) 
	{
		if(marcadores.get(provincia1) == null || marcadores.get(provincia2) == null) return;
		
		String clave = this.generarClaveParaMapAristas(provincia1, provincia2);
		
		Coordinate c1 = marcadores.get(provincia1).getCoordinate();
		Coordinate c2 = marcadores.get(provincia2).getCoordinate();
		
		if(aristas.get(clave) == null)
		{
			MapPolygon arista = new MapPolygonImpl(c1, c2, c1);
			getMapa().addMapPolygon(arista);
			aristas.put(clave, arista);
		}
	}
	
	public void borrarLineaEntreDosProvincias(String provincia1, String provincia2)
	{
		String clave = this.generarClaveParaMapAristas(provincia1, provincia2);
		
		if(obtenerAristas().containsKey(clave))
		{
			getMapa().removeMapPolygon(aristas.get(clave));
			aristas.remove(clave);
		}
	}
	
	public void limpiarMapa()
	{
	    // Eliminar todos los marcadores del mapa
	    for(MapMarkerDot marcador : marcadores.values())
	    {
	        getMapa().removeMapMarker(marcador);
	    }


	    // Eliminar todas las aristas del mapa
	    for(MapPolygon arista : aristas.values())
	    {
	        getMapa().removeMapPolygon(arista);
	    }

	    marcadores.clear();
	    aristas.clear();

	    getMapa().repaint();
	}

	public void centrarMapaEnCoordenadas(double latitud, double longitud, int zoom) {
		
		limpiarMapa();
		Coordinate coordenada = new Coordinate(latitud, longitud);
		getMapa().setDisplayPosition(coordenada, zoom);
		
	}
	
	public boolean existeAristaDibujadaEnMapa(String provincia1, String provincia2)
	{
		String clave = generarClaveParaMapAristas(provincia1, provincia2);
		return aristas.containsKey(clave);
	}
	
	public boolean existeMarcadorEnMapa(String provincia)
	{
		return marcadores.containsKey(provincia);
	}
}

