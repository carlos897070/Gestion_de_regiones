package bridge;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.JOptionPane;
import org.openstreetmap.gui.jmapviewer.MapMarkerDot;
import data.Pais;
import data.Paises;
import data.Provincia;
import data.Provincias;
import model.Arista;
import model.FachadaRegiones;
import model.Grafo;
import view.VistaPrincipal;

public class Presenter {

    private Grafo grafo;
    private VistaPrincipal vista;
    private Paises paises;
    private Provincias provincias;
    private ArrayList<Set<Integer>> regionesObtenidas;
    private Grafo grafoSeleccionado;
    private FachadaRegiones fachada;

    public Presenter(Grafo grafo, VistaPrincipal vista)
    {
        this.grafo = grafo;
        this.vista = vista;
        this.paises = new Paises();
        this.provincias = new Provincias();
        this.regionesObtenidas = new ArrayList<>();
        this.fachada = new FachadaRegiones();
    }
    
    public void iniciarApp()
    {
    	configurarEventosDeBotones();
    }

    private void configurarEventosDeBotones()
    {
        vista.getPanelSuperior().getBotonSeleccionar().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String pais = vista.getPanelSuperior().getPaisSeleccionado();
                
                if(!seSeleccionoUnPais(pais)) return;
                
                provincias.generarProvincias(pais);
                ubicarMapa(pais);
                mostrarProvinciasEnScrollPane();
                construirGrafo();
                actulizarPanelRegiones();
                vaciarCamposDeTexto();
                vista.getPanelCentral().limpiarAristas();
            }
        });

        vista.getPanelCentral().getBotonAgregarVertice().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                agregarMarcadorEnMapa();
            }
        });

        vista.getPanelCentral().getBotonQuitarVertice().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                eliminarMarcadorDeMapa();
            }
        });

        vista.getPanelCentral().getBotonAgregarArista().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                dibujarAristaEnMapa();
            }
        });

        vista.getPanelCentral().getBotonEliminarArista().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                borrarAristaDeMapa();
            }
        });

        vista.getPanelCentral().getBotonMostrarNombreProvincia().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                mostrarNombreProvincia();
            }
        });

        vista.getPanelCentral().getBotonOcultarNombreProvincia().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                ocultarNombreProvincia();
            }
        });

        vista.getPanelInferior().getBotonCalcularRegiones().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                calcularRegiones();
            }
        });
        
        vista.getPanelInferior().getBotonMostrarEnMapa().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                dibujarRegionesEnMapa();
            }
        });
        
        vista.getPanelInferior().getBotonGrafoOriginal().addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

            	mostrarGrafoOriginal();
            }
        });
    }
    
    
    // Comprueba que se haya ingresado un pais
    public boolean seSeleccionoUnPais(String s)
    {
    	if(s.equals("Seleccione un país"))
        {
        	JOptionPane.showMessageDialog(null,
        			"Ingrese un país para comenzar",
        			"Ningun país seleccionado",
        			JOptionPane.INFORMATION_MESSAGE);
        	return false;
        }
    	
    	return true;
    }
    
    public boolean seSeleccionoPaisOProvincia()
    {
    	ArrayList<Provincia> provinciasTotales = provincias.getProvincias();
        ArrayList<String> provinciasSeleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();
        
    	// Comprobar que se haya seleccionado un pais y que se haya seleccionado alguna provincia
        if(provinciasTotales.isEmpty())
        {
        	JOptionPane.showMessageDialog(null,
        			"Ingrese un país para comenzar",
        			"Ningun país seleccionado",
        			JOptionPane.INFORMATION_MESSAGE);
        	return false;
        }
        else if(provinciasSeleccionadas.isEmpty())
        {
        	JOptionPane.showMessageDialog(null,
        			"Seleccione al menos una provincia",
        			"Ninguna provincia seleccionada",
        			JOptionPane.INFORMATION_MESSAGE);
        	return false;
        }
        
        return true;
    }
    
    private void ubicarMapa(String nombrePais)
    {
        Pais pais = paises.buscarPais(nombrePais);

        if (pais != null) {
        	
        	vista.getPanelMapa().centrarMapaEnCoordenadas(pais.getLatitud(), pais.getLongitud(), pais.getZoom());
        }
    }

    // Construir grafo inicial del tamaño de la cantidad de provincias del pais
    private void construirGrafo()
    {
        ArrayList<Provincia> listaProvincias = provincias.getProvincias();
        this.grafo = new Grafo(listaProvincias.size());
        fachada.configurar(grafo, listaProvincias);
    }
    
    // Agrega un marcador al mapa de las provincias que esten seleccionadas
    private void agregarMarcadorEnMapa()
    {
    	if(!seSeleccionoPaisOProvincia()) return;
    	
        ArrayList<Provincia> provinciasTotales = provincias.getProvincias();
        ArrayList<String> provinciasSeleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();
        
        for(Provincia provincia : provinciasTotales)
        {
            if(provinciasSeleccionadas.contains(provincia.getNombre()))
            {
                vista.getPanelMapa().agregarMarcadorEnCoordenada(
                         provincia.getNombre(),
                         provincia.getLatitud(),
                         provincia.getLongitud()
                     );
            }
        }
    }

     // Elimina el marcador del mapa de las provincias que esten seleccionadas y no esten conectadas a alguna arista
	 private void eliminarMarcadorDeMapa()
	 {
	     if (!seSeleccionoPaisOProvincia()) return;
	
	     ArrayList<String> provinciasSeleccionadas =
	         vista.getPanelCentral().obtenerProvinciasSeleccionadas();
	
	     ArrayList<Arista> aristasActuales = getGrafo().obtenerAristas();
	
	     for (String provinciaSeleccionada : provinciasSeleccionadas)
	     {
	         boolean estaConectada = false;
	
	         for (Arista arista : aristasActuales)
	         {
	             String nombreProvinciaOrigen = provincias.getProvincias().get(arista.getOrigen()).getNombre();
	
	             String nombreProvinciaDestino = provincias.getProvincias().get(arista.getDestino()).getNombre();
	
	             if (provinciaSeleccionada.equals(nombreProvinciaOrigen) || provinciaSeleccionada.equals(nombreProvinciaDestino))
	             {
	                 estaConectada = true;
	                 break;
	             }
	         }
	
	         if (!estaConectada)
	         {
	             vista.getPanelMapa().borrarMarcadorDeProvincia(provinciaSeleccionada);
	         }
	     }
	 }
    
    // Muestra el nombre de una provincia seleccionada en el mapa
    private void mostrarNombreProvincia()
    {
        vista.getPanelMapa().dibujarNombreDeProvinciaEnMapa();
    }

    // Oculta el nombre una provincia seleccionada en el mapa
    private void ocultarNombreProvincia()
    {
        vista.getPanelMapa().borrarNombreDeProvinciaEnMapa();
    }

    private void agregarAristaEnGrafo(String provincia1, String provincia2, int peso) {
        fachada.agregarArista(provincia1, provincia2, peso);
    }

    private void eliminarAristaDeGrafo(String provincia1, String provincia2) {
        fachada.eliminarArista(provincia1, provincia2);
    }


    // Dibuja una arista entre dos provincias seleccionadas y previamente marcadas en el mapa
    private void dibujarAristaEnMapa()
    {
    	if(!seSeleccionoPaisOProvincia()) return;
    	
        ArrayList<String> provinciasSeleccionadas = vista.getPanelCentral().obtenerProvinciasSeleccionadas();

        String peso = vista.getPanelCentral().getPesoSeleccionado();

        try {
		    // Garantiza que solo se puede seguir si hay dos provincias seleccionadas
		    if(provinciasSeleccionadas.size() != 2 || peso.isEmpty())
		    {
		        return;
		    }
		    
		    // Garantiza que solo se puede seguir si las provincias estan marcadas en el mapa
		    if(!vista.getPanelMapa().existeMarcadorEnMapa(provinciasSeleccionadas.get(0))
		    		|| !vista.getPanelMapa().existeMarcadorEnMapa(provinciasSeleccionadas.get(1)))
		    {
		    	return;
		    }
		    
		    // Solo se dibuja si previamente no esta dibujada en el mapa
		    if(!vista.getPanelMapa().existeAristaDibujadaEnMapa(provinciasSeleccionadas.get(0), provinciasSeleccionadas.get(1)))
		    {
		    	vista.getPanelCentral().aplicarAristasEnScrollPane(
			    		provinciasSeleccionadas.get(0), 
			    		provinciasSeleccionadas.get(1), 
			    		Integer.parseInt(peso));
		    	
		    	vista.getPanelMapa().dibujarLineaEntreDosProvincias(
		       		 provinciasSeleccionadas.get(0),
		       		 provinciasSeleccionadas.get(1)
		                );
		
		       agregarAristaEnGrafo(
		           provinciasSeleccionadas.get(0),
		           provinciasSeleccionadas.get(1),
		           Integer.parseInt(peso)
		           );
		    }
        }catch(NumberFormatException e)
        {
        	JOptionPane.showMessageDialog(null,
        			"El peso debe ser un numero",
        			"Error de input",
        			JOptionPane.ERROR_MESSAGE);
        }
    }

    // Borra la arista que conecta las dos provincias seleccionadas
    private void borrarAristaDeMapa()
    {
        if (!seSeleccionoPaisOProvincia()) return;

        ArrayList<String> provinciasSeleccionadas =
                vista.getPanelCentral().obtenerProvinciasSeleccionadas();

        if (provinciasSeleccionadas.size() != 2)
        {
            return;
        }

        String provincia1 = provinciasSeleccionadas.get(0);
        String provincia2 = provinciasSeleccionadas.get(1);

        if(vista.getPanelMapa().existeAristaDibujadaEnMapa(provincia1, provincia2))
        {
            // Borramos la arista del grafo.
            eliminarAristaDeGrafo(provincia1, provincia2);

            // Borramos la línea del mapa.
            vista.getPanelMapa().borrarLineaEntreDosProvincias(
                    provincia1, provincia2);

            // Borramos la etiqueta del JScrollPane.
            vista.getPanelCentral().eliminarNombreDeAristaDeScrollPaneAristas(
                    provincia1, provincia2, 0);
        }
    }



    // Muestra las provincias del pais seleccionado
    private void mostrarProvinciasEnScrollPane()
    {
        ArrayList<Provincia> provinciasTotales = provincias.getProvincias();

        vista.getPanelCentral().aplicarProvincias(provinciasTotales);
    }
    
    // Calcula las regiones elegidas por el usuario
    private void calcularRegiones()
    {
    	if(!seSeleccionoPaisOProvincia()) return;
    	
    	String cantidadDeRegiones = vista.getPanelInferior().obtenerNumeroDeRegionesIngresadas();

        if(cantidadDeRegiones.isEmpty() || getGrafo() == null)
        {
        	JOptionPane.showMessageDialog(null,
        			"Algunos campos están vacios",
        			"Error de entrada",
        			JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
		    // Obtenemos las provincias que actualmente tienen marcador en el mapa.
		    Map<String, MapMarkerDot> marcadores = vista.getPanelMapa().obtenerMarcadores();
		
		    // Convertimos los nombres de las provincias seleccionadas a sus índices originales.
		    Set<Integer> verticesSeleccionados = obtenerIndicesDeProvinciasConMarcador(marcadores);
		
		    //Si no hay vértices seleccionados no podemos calcular regiones.
		    if(verticesSeleccionados.isEmpty())
		    {
		        return;
		    }
		
		    //  Construimos un grafo que contiene solamente los vértices seleccionados y 
		    // las aristas correspondientes que se encuentran dibujados en el mapa.
		    this.grafoSeleccionado = getGrafo().subgrafo(verticesSeleccionados);
		
		    // Obetener componentes conexas
		    ArrayList<Set<Integer>> regiones = grafoSeleccionado.dividirEnComponentesConexas(Integer.parseInt(cantidadDeRegiones));
		    this.regionesObtenidas = regiones;
		
		    // Como las componentes conexas contienen los indices de las provincias se convierte 
		    // a una lista de listas de nombres de las provincias que corresponden a las comoponentes conexas
		    ArrayList<ArrayList<String>> listaDeListasDeProvincias = convertirIndicesAProvincias(regiones);
		    
		    vista.getPanelInferior().aplicarRegionesObtenidas(listaDeListasDeProvincias);
        }
        catch(IllegalArgumentException e)
        {
        	JOptionPane.showMessageDialog(null,
        			"El grafo construido no es conexo",
        			"Grafo invalido",
        			JOptionPane.ERROR_MESSAGE
        			);
        	return;
        }
    }

    // Obtiene los índices originales de las provincias que actualmente tienen marcador en el mapa.
    private Set<Integer> obtenerIndicesDeProvinciasConMarcador(Map<String, MapMarkerDot> marcadores)
    {
        Set<Integer> indices = new HashSet<>();

        ArrayList<Provincia> provinciasTotales = provincias.getProvincias();

        for(String nombreProvinciaActual : marcadores.keySet())
        {
        	int indice = 0;
        	while(!nombreProvinciaActual.equals(provinciasTotales.get(indice).getNombre()))
        	{
        		indice++;
        	}
        	indices.add(indice);
        }

        return indices;
    }

    // Convierte una lista de indices de provincias a una lista de nombres de provincias
    private ArrayList<ArrayList<String>> convertirIndicesAProvincias(ArrayList<Set<Integer>> listaDeConjuntosDeIndices)
    {
        ArrayList<ArrayList<String>> listaDeListasDeProvincias = new ArrayList<>();

        ArrayList<Provincia> provinciasTotales = provincias.getProvincias();

        for(Set<Integer> conjuntoIndices : listaDeConjuntosDeIndices)
        {
            ArrayList<String> listaDeProvincias = new ArrayList<>();

            for(Integer indice : conjuntoIndices)
            {
                String nombreProvincia = provinciasTotales.get(indice).getNombre();

                listaDeProvincias.add(nombreProvincia);
            }

            listaDeListasDeProvincias.add(listaDeProvincias);
        }

        return listaDeListasDeProvincias;
    }
    
    private void dibujarRegionesEnMapa()
    {
    	if(!seSeleccionoPaisOProvincia()) return;
    	
        if(regionesObtenidas.isEmpty() || grafoSeleccionado == null)
        {
        	JOptionPane.showMessageDialog(null,
        			"Algunos campos están vacios",
        			"Error de entrada",
        			JOptionPane.ERROR_MESSAGE);
            return;
        }

        vista.getPanelMapa().limpiarMapa();

        ArrayList<Provincia> provinciasTotales = provincias.getProvincias();

        // Dibujar los vertices de cada region
        for(Set<Integer> region : regionesObtenidas)
        {
            for(Integer indiceProvincia : region)
            {
                Provincia provincia = provinciasTotales.get(indiceProvincia);

                vista.getPanelMapa().agregarMarcadorEnCoordenada(
                        provincia.getNombre(),
                        provincia.getLatitud(),
                        provincia.getLongitud()
                );
            }
        }

        // Obtener solamente las aristas del AGM resultante
        ArrayList<Arista> aristasDeRegiones = grafoSeleccionado.obtenerAristasDeRegiones();

        // Dibujar solamente esas aristas
        for(Arista arista : aristasDeRegiones)
        {
            int origen = arista.getOrigen();
            int destino = arista.getDestino();

            Provincia provinciaOrigen = provinciasTotales.get(origen);

            Provincia provinciaDestino = provinciasTotales.get(destino);

            vista.getPanelMapa().dibujarLineaEntreDosProvincias(
                    provinciaOrigen.getNombre(),
                    provinciaDestino.getNombre()
                    );
        }
    }
    
    private void mostrarGrafoOriginal()
    {
        if(getGrafo() == null || getGrafo().vertices() == 0)
        {
        	JOptionPane.showMessageDialog(null,
        			"Algunos campos están vacios",
        			"Error de entrada",
        			JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Guardamos los vértices seleccionados antes de limpiar
        Set<Integer> verticesSeleccionados = obtenerIndicesDeProvinciasConMarcador(vista.getPanelMapa().obtenerMarcadores());

        // Limpiamos el mapa
        vista.getPanelMapa().limpiarMapa();

        // Volvemos a dibujar los vértices
        for(Integer indice : verticesSeleccionados)
        {
            Provincia provincia = provincias.getProvincias().get(indice);

            vista.getPanelMapa().agregarMarcadorEnCoordenada(
                    provincia.getNombre(),
                    provincia.getLatitud(),
                    provincia.getLongitud()
            );
        }

        // Dibujamos todas las aristas originales
        ArrayList<Arista> aristas = getGrafo().obtenerAristas();

        for(Arista arista : aristas)
        {
            int origen = arista.getOrigen();
            int destino = arista.getDestino();

            Provincia provinciaOrigen = provincias.getProvincias().get(origen);

            Provincia provinciaDestino = provincias.getProvincias().get(destino);

            vista.getPanelMapa().dibujarLineaEntreDosProvincias(
            		provinciaOrigen.getNombre(),
            		provinciaDestino.getNombre()
            );
        }
    }
    
    private void actulizarPanelRegiones()
    {
    	vista.getPanelInferior().limpiarPanelRegiones();
    }
    
    private void vaciarCamposDeTexto()
    {
    	vista.getPanelCentral().getCampoDeTextoParaPeso().setText("");
    	vista.getPanelInferior().getCampoDeTextoCantidad().setText("");
    }
    
    public void aplicarGrafoRandom()
    {
    	Grafo grafo = generarGrafoRandom();
    	
    	ArrayList<Provincia> provinciasTotales = provincias.getProvincias();
    	
    	for(int k = 0; k < provinciasTotales.size(); k++)
        {
    		if(grafo.gradoVertice(k) > 0)
    		{
    			vista.getPanelMapa().agregarMarcadorEnCoordenada(
                        provincias.getProvincias().get(k).getNombre(),
                        provincias.getProvincias().get(k).getLatitud(),
                        provincias.getProvincias().get(k).getLongitud());
    		}
        }
    	
    	ArrayList<Arista> aristas = grafo.obtenerAristas();
    	
    	for(Arista arista : aristas)
    	{
    		vista.getPanelCentral().aplicarAristasEnScrollPane(
		    		provincias.getProvincias().get(arista.getOrigen()).getNombre(), 
		    		provincias.getProvincias().get(arista.getDestino()).getNombre(), 
		    		arista.getPeso());
	    	
	    	vista.getPanelMapa().dibujarLineaEntreDosProvincias(
	    			provincias.getProvincias().get(arista.getOrigen()).getNombre(),
	    			provincias.getProvincias().get(arista.getDestino()).getNombre()
	                );
    	}
    }
    
    public Grafo generarGrafoRandom()
    {
    	this.grafo = this.grafo.aleatorio();
    	
    	return this.grafo;
    }

    public Grafo getGrafo()
    {
        return this.grafo;
    }
}