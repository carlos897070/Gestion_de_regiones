package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import data.Provincia;

public class PanelCentral {
	
	private JPanel principal, panelProvincias, panelAristas;
	private JScrollPane selectorDeProvincias, visorDeAristas;
	private JButton botonAgregarVerticeAMapa, botonQuitarVerticeDeMapa, 
		botonAgregarArista, botonEliminarArista, botonMostrarNombreProvincia, botonOcultarNombreProvincia;
	private JLabel infoSobreAristas, labelPeso;
	private JTextField campoDeTextoParaPeso;
	private ArrayList<JCheckBox> checksProvincias;
	private Map<String, JLabel> aristas;
	private int anchoPrincipal, altoPrincipal;
	private Color colorPanelPrincipal, colorBotones;
	
	
	public PanelCentral()
	{
		this.setPrincipal(new JPanel());
		this.panelProvincias = new JPanel();
		this.panelAristas = new JPanel();
		
		this.selectorDeProvincias = new JScrollPane();
		this.visorDeAristas = new JScrollPane();
		this.checksProvincias = new ArrayList<JCheckBox>();
		this.aristas = new HashMap<>();
		
		this.botonAgregarVerticeAMapa = new BotonRedondeado();
		this.botonQuitarVerticeDeMapa = new BotonRedondeado();
		this.botonAgregarArista = new BotonRedondeado();
		this.botonEliminarArista = new BotonRedondeado();
		this.botonMostrarNombreProvincia = new BotonRedondeado();
		this.botonOcultarNombreProvincia = new BotonRedondeado();
		
		this.infoSobreAristas = new JLabel();
		this.labelPeso = new JLabel();
		
		this.campoDeTextoParaPeso = new JTextField();
		
        this.anchoPrincipal = 700;
        this.altoPrincipal = 280;
        this.colorPanelPrincipal = new Color(190, 125, 65);
        this.colorBotones = new Color(245, 220, 170);
        
        configurarPanelPrincipal();
	}
	
	private void configurarPanelPrincipal()
	{
		getPrincipal().setLayout(null);
		getPrincipal().setSize(anchoPrincipal, altoPrincipal);
		getPrincipal().setBackground(colorPanelPrincipal);
		
		configurarSelectorDeProvincias();
		getPrincipal().add(selectorDeProvincias);
		
		configurarVisorAristas();
		getPrincipal().add(getScrollPaneAristas());
		
		configurarLabelInfoSobreAristas();
		getPrincipal().add(infoSobreAristas);
		
		configurarLabelPeso();
		getPrincipal().add(labelPeso);
		
		configurarCampoDeTextoParaPeso();
		getPrincipal().add(campoDeTextoParaPeso);
		
		configurarBotonAgregarVertice();
		getPrincipal().add(botonAgregarVerticeAMapa);
		
		configurarBotonQuitarVertice();
		getPrincipal().add(botonQuitarVerticeDeMapa);
		
		configurarBotonMostrarNombreProvincia();
		getPrincipal().add(botonMostrarNombreProvincia);
		
		configurarBotonOcultarNombreProvincia();
		getPrincipal().add(botonOcultarNombreProvincia);
		
		configurarBotonAgregarArista();
		getPrincipal().add(botonAgregarArista);
		
		configurarBotonEliminarArista();
		getPrincipal().add(botonEliminarArista);
	}
	
	private void configurarPanelProvincias()
	{
		getPanelProvincias().setLayout(new BoxLayout(getPanelProvincias(), BoxLayout.Y_AXIS));
		getPanelProvincias().setBackground(colorBotones);
		
		JLabel titulo = new JLabel("Seleccionar provincias:");
		getPanelProvincias().add(titulo);
	}
	
	private void configurarSelectorDeProvincias()
	{
		configurarPanelProvincias();
		getScrollPaneProvincias().setViewportView(panelProvincias);
		getScrollPaneProvincias().setBounds(0, 0, 235, 200);
	}
	
	private void configurarPanelAristas()
	{
		getPanelAristas().setLayout(new BoxLayout(getPanelAristas(), BoxLayout.Y_AXIS));
		getPanelAristas().setBackground(colorBotones);
		
		JLabel titulo = new JLabel("Aristas formadas: ");
		getPanelAristas().add(titulo);
	}
	
	private void configurarVisorAristas()
	{
		configurarPanelAristas();
		getScrollPaneAristas().setViewportView(getPanelAristas());
		getScrollPaneAristas().setBounds(425, 0, 275, 200);
	}
	
	private void configurarLabelInfoSobreAristas()
	{
		this.infoSobreAristas.setText("Para agregar una arista seleccione dos provincias\n "
				+ "\nluego eliga el peso y haga click en agregar arista.");
		this.infoSobreAristas.setBounds(1, 210, anchoPrincipal, 15);
		this.infoSobreAristas.setForeground(Color.WHITE);
		this.infoSobreAristas.setFont(new Font("Arial", Font.BOLD, 13));
	}
	
	private void configurarLabelPeso()
	{
		this.labelPeso.setText("Peso:");
		this.labelPeso.setBounds(1, 245, 40, 15);
		this.labelPeso.setForeground(Color.WHITE);
		this.labelPeso.setFont(new Font("Arial", Font.BOLD, 13));
	}
	
	private void configurarCampoDeTextoParaPeso()
	{
		getCampoDeTextoParaPeso().setBounds(45, 235, 40, 30);
		getCampoDeTextoParaPeso().setBackground(colorBotones);
		getCampoDeTextoParaPeso().setFont(new Font("Arial", Font.BOLD, 13));
	}

	public void aplicarProvincias(ArrayList<Provincia> provincias) {

		getPanelProvincias().removeAll();
	    this.checksProvincias.clear();

	    JLabel titulo = new JLabel("Seleccionar provincias:");
	    getPanelProvincias().add(titulo);

	    JCheckBox seleccionarTodas = agregarCheckBoxSeleccionarTodas();

	    for(Provincia prov : provincias)
	    {
	        JCheckBox checkProvincia = new JCheckBox(prov.getNombre());

	        checkProvincia.setOpaque(false);
	        this.checksProvincias.add(checkProvincia);
	        getPanelProvincias().add(checkProvincia);

	        checkProvincia.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {

	                boolean todasSeleccionadas = true;

	                for(JCheckBox check : checksProvincias)
	                {
	                    if(!check.isSelected())
	                    {
	                        todasSeleccionadas = false;
	                    }
	                }

	                seleccionarTodas.setSelected(todasSeleccionadas);
	            }
	        });
	    }

	    getPanelProvincias().revalidate();
	    getPanelProvincias().repaint();
	}
	
	private JCheckBox agregarCheckBoxSeleccionarTodas()
	{
		JCheckBox seleccionarTodas = new JCheckBox("Seleccionar todas");
		seleccionarTodas.setOpaque(false);
	    this.panelProvincias.add(seleccionarTodas);
	    
	    seleccionarTodas.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent e) {
	    		
	    		boolean seleccionado = seleccionarTodas.isSelected();
	    		
	    		for(JCheckBox check : checksProvincias)
	            {
	                check.setSelected(seleccionado);
	            }
	    	}
	    });
	    
	    return seleccionarTodas;
	}
	
	public ArrayList<String> obtenerProvinciasSeleccionadas()
	{
		ArrayList<String> seleccionadas = new ArrayList<>();
		
		for(JCheckBox check : checksProvincias)
		{
			if(check.isSelected())
			{
				seleccionadas.add(check.getText());
			}
		}
		
		return seleccionadas;
	}
	
	public void configurarBotonAgregarVertice()
	{
		getBotonAgregarVertice().setText("Agregar vertice");
		getBotonAgregarVertice().setBounds(260, 10, 140, 30);
		getBotonAgregarVertice().setFont(new Font("Segoe Print", Font.BOLD, 12));
		getBotonAgregarVertice().setToolTipText("Agregar marcador al mapa de la provincia seleccionada");
	}
	
	public void configurarBotonQuitarVertice()
	{
		getBotonQuitarVertice().setText("Eliminar vertice");
		getBotonQuitarVertice().setBounds(260, 60, 140, 30);
		getBotonQuitarVertice().setFont(new Font("Segoe Print", Font.BOLD, 12));
		getBotonQuitarVertice().setToolTipText("Elimina marcador del mapa de la provincia seleccionada");
	}
	
	public void configurarBotonAgregarArista()
	{
		getBotonAgregarArista().setText("Agregar arista");
		getBotonAgregarArista().setBounds(100, 235, 140, 30);
		getBotonAgregarArista().setFont(new Font("Segoe Print", Font.BOLD, 12));
		getBotonAgregarArista().setToolTipText("Agrega una arista/linea entre dos marcadores");
	}
	
	public void configurarBotonEliminarArista()
	{
		getBotonEliminarArista().setText("Eliminar arista");
		getBotonEliminarArista().setBounds(260, 235, 140, 30);
		getBotonEliminarArista().setFont(new Font("Segoe Print", Font.BOLD, 12));
		getBotonEliminarArista().setToolTipText("Elimina una arista/linea entre dos marcadores");
	}
	
	public void configurarBotonMostrarNombreProvincia()
	{
		getBotonMostrarNombreProvincia().setText("Mostrar nombre");
		getBotonMostrarNombreProvincia().setBounds(260, 110, 140, 30);
		getBotonMostrarNombreProvincia().setFont(new Font("Segoe Print", Font.BOLD, 12));
		getBotonMostrarNombreProvincia().setToolTipText("Mostrar en el mapa el nombre de la provincia seleccionada");
		
	}
	
	public void configurarBotonOcultarNombreProvincia()
	{
		getBotonOcultarNombreProvincia().setText("Ocultar nombre");
		getBotonOcultarNombreProvincia().setBounds(260, 160, 140, 30);
		getBotonOcultarNombreProvincia().setFont(new Font("Segoe Print", Font.BOLD, 12));
		getBotonOcultarNombreProvincia().setToolTipText("Ocultar nombre del mapa de la provincia seleccionada");
	}
	
	public JPanel getPrincipal() {
		return principal;
	}

	public void setPrincipal(JPanel principal) {
		this.principal = principal;
	}
	
	public int getAnchoPrincipal()
	{
		return this.anchoPrincipal;
	}
	
	public int getAltoPrincipal()
	{
		return this.altoPrincipal;
	}
	
	public JButton getBotonAgregarVertice()
	{
		return this.botonAgregarVerticeAMapa;
	}
	
	public JButton getBotonQuitarVertice()
	{
		return this.botonQuitarVerticeDeMapa;
	}
	
	public JButton getBotonAgregarArista() {
		
		return this.botonAgregarArista;
	}

	public JButton getBotonEliminarArista() {
		
		return this.botonEliminarArista;
	}
	
	public JButton getBotonMostrarNombreProvincia() {
		
		return this.botonMostrarNombreProvincia;
	}
	
	public JButton getBotonOcultarNombreProvincia() {
		
		return this.botonOcultarNombreProvincia;
	}
	
	public String getPesoSeleccionado()
	{
		return this.campoDeTextoParaPeso.getText();		
	}
	
	public JPanel getPanelProvincias()
	{
		return this.panelProvincias;
	}
	
	public JPanel getPanelAristas()
	{
		return this.panelAristas;
	}
	
	public JScrollPane getScrollPaneProvincias()
	{
		return this.selectorDeProvincias;
	}
	
	public JScrollPane getScrollPaneAristas()
	{
		return this.visorDeAristas;
	}
	
	public JTextField getCampoDeTextoParaPeso()
	{
		return this.campoDeTextoParaPeso;
	}
	
	public Map<String, JLabel> getMapAristas()
	{
	    return this.aristas;
	}
	
	private String generarClaveArista(String origen, String destino)
	{
	    if(origen.compareTo(destino) < 0)
	    {
	        return origen + "-" + destino;
	    }

	    return destino + "-" + origen;
	}

	public void aplicarAristasEnScrollPane(String origen, String destino, int peso)
	{
	    String clave = generarClaveArista(origen, destino);

	    JLabel arista = new JLabel(
	    	    "<html>" 
	    	    		+ "."+origen + " - " + destino + "<br>" +
	    	    		".Peso/Relacion: " + peso + "<br>" + "<br>" +
	    	    "</html>"
	    	);

	    getPanelAristas().add(arista);
	    aristas.put(clave, arista);

	    getPanelAristas().revalidate();
	    getPanelAristas().repaint();
	}

	public void eliminarNombreDeAristaDeScrollPaneAristas(String origen, String destino, int peso)
	{
	    String clave = generarClaveArista(origen, destino);

	    JLabel arista = aristas.get(clave);
	    
	    if(arista != null)
	    {
	        getPanelAristas().remove(arista);
	        getPanelAristas().revalidate();
	        getPanelAristas().repaint();
	    }
	    
	    aristas.remove(clave);
	}
	
	public void limpiarAristas()
	{
	    aristas.clear();
	    getPanelAristas().removeAll();
	    getPanelAristas().revalidate();
	    getPanelAristas().repaint();
	    JLabel titulo = new JLabel("Aristas formadas:");
		getPanelAristas().add(titulo);
	}
}
