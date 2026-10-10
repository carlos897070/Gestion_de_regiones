package view;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class PanelInferior {

	private JPanel principal, panelRegiones;
	private JLabel labelTituloInfo, labelCantidad;
	private JTextField campoDeTextoParaCantidad;
	private JButton botonCalcularRegiones, botonMostrarEnMapa, botonGrafoInicial;
	private JScrollPane regiones;
	private int anchoPrincipal, altoPrincipal;
	private Color colorPanelPrincipal, colorBotones;
	
	public PanelInferior()
	{
		this.principal = new JPanel();
		this.panelRegiones = new JPanel();
		
		this.labelTituloInfo = new JLabel();
		this.labelCantidad = new JLabel();
		
		this.campoDeTextoParaCantidad = new JTextField();
		
		this.botonCalcularRegiones = new BotonRedondeado();
		this.botonMostrarEnMapa = new BotonRedondeado();
		this.botonGrafoInicial = new BotonRedondeado();
		
		this.regiones = new JScrollPane();
		this.anchoPrincipal = 700;
		this.altoPrincipal = 170;
		this.colorPanelPrincipal = new Color(190, 125, 65);
		this.colorBotones = new Color(245, 220, 170);
		
		configurarPanelPrincipal();
	}
	
	public void configurarPanelPrincipal()
	{
		getPrincipal().setLayout(null);
		getPrincipal().setBackground(colorPanelPrincipal);
		getPrincipal().setSize(anchoPrincipal, altoPrincipal);
		
		configurarLabelTitulo();
		getPrincipal().add(getLabelTitulo());
		
		configurarLabelCantidad();
		getPrincipal().add(getLabelCantidad());
		
		configurarCampoDeTextoCantdad();
		getPrincipal().add(getCampoDeTextoCantidad());
		
		configurarBotonCalcularRegiones();
		getPrincipal().add(getBotonCalcularRegiones());
		
		configurarScrollPaneRegiones();
		getPrincipal().add(getRegiones());
		
		configurarBotonMostrarEnMapa();
		getPrincipal().add(getBotonMostrarEnMapa());
		
		configurarBotonGrafoOriginal();
		getPrincipal().add(getBotonGrafoOriginal());
		
	}
	
	public void configurarLabelTitulo()
	{
		getLabelTitulo().setText("Ingrese la cantidad de regiones que desea obtener");
		getLabelTitulo().setBounds(1, 10, 350, 15);
		getLabelTitulo().setForeground(Color.WHITE);
		getLabelTitulo().setFont(new Font("Arial", Font.BOLD, 13));
	}
	
	public void configurarLabelCantidad()
	{
		getLabelCantidad().setText("Cantidad:");
		getLabelCantidad().setBounds(1, 40, 65, 15);
		getLabelCantidad().setForeground(Color.WHITE);
		getLabelCantidad().setFont(new Font("Arial", Font.BOLD, 13));
	}
	
	private void configurarCampoDeTextoCantdad()
	{
		getCampoDeTextoCantidad().setBounds(70, 30, 40, 30);
		getCampoDeTextoCantidad().setBackground(colorBotones);
		getCampoDeTextoCantidad().setFont(new Font("Arial", Font.BOLD, 13));
	}
	
	private void configurarBotonCalcularRegiones()
	{
		getBotonCalcularRegiones().setText("Calcular regiones");
		getBotonCalcularRegiones().setBounds(120, 70, 150, 30);
		getBotonCalcularRegiones().setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	private void configurarBotonMostrarEnMapa()
	{
		getBotonMostrarEnMapa().setText("Mostrar regiones");
		getBotonMostrarEnMapa().setBounds(40, 120, 150, 30);
		getBotonMostrarEnMapa().setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	private void configurarBotonGrafoOriginal()
	{
		getBotonGrafoOriginal().setText("Grafo original");
		getBotonGrafoOriginal().setBounds(200, 120, 150, 30);
		getBotonGrafoOriginal().setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	private void configurarPanelRegiones()
	{
		getPanelRegiones().setLayout(new BoxLayout(getPanelRegiones(), BoxLayout.Y_AXIS));
		getPanelRegiones().setBackground(colorBotones);
		
		JLabel titulo = new JLabel("Regiones obtenidas:");
		getPanelRegiones().add(titulo);
	}
	
	private void configurarScrollPaneRegiones()
	{
		configurarPanelRegiones();
		getRegiones().setViewportView(getPanelRegiones());
		getRegiones().setBounds(420, 0, 300, 170);
	}
	
	public void aplicarRegionesObtenidas(ArrayList<ArrayList<String>> listaDeListasDeProvincias)
	{
		// Borra las regiones anteriores
	    getPanelRegiones().removeAll();
	    
	    // Título
	    JLabel titulo = new JLabel("Regiones obtenidas:");
	    getPanelRegiones().add(titulo);
	    
		for(int listaDeProvincias = 0; listaDeProvincias < listaDeListasDeProvincias.size(); listaDeProvincias++)
		{
			int valorRegion = listaDeProvincias+1;
			JLabel nombreRegion = new JLabel("Region " + valorRegion + ":");
			getPanelRegiones().add(nombreRegion);
			
			for(int provincia = 0; provincia < listaDeListasDeProvincias.get(listaDeProvincias).size(); provincia++)
			{
				
				JLabel nombreProvincia = new JLabel("      . " + listaDeListasDeProvincias.get(listaDeProvincias).get(provincia));
				getPanelRegiones().add(nombreProvincia);
			}
		}
		
		// Le avisamos a Swing que cambió el contenido
	    getPanelRegiones().revalidate();
	    getPanelRegiones().repaint();
	}
	
	public void limpiarPanelRegiones()
	{
		getPanelRegiones().removeAll();
		JLabel titulo = new JLabel("Regiones obtenidas:");
	    getPanelRegiones().add(titulo);
	    getPanelRegiones().revalidate();
	    getPanelRegiones().repaint();
	}
	
	public JPanel getPrincipal()
	{
		return this.principal;
	}
	
	public void setPrincipal(JPanel panel)
	{
		this.principal = panel;
	}

	public int getAnchoPrincipal() {
		return anchoPrincipal;
	}

	public void setAnchoPrincipal(int anchoPrincipal) {
		this.anchoPrincipal = anchoPrincipal;
	}

	public int getAltoPrincipal() {
		return altoPrincipal;
	}

	public void setAltoPrincipal(int altoPrincipal) {
		this.altoPrincipal = altoPrincipal;
	}
	
	public JLabel getLabelTitulo()
	{
		return this.labelTituloInfo;
	}
	
	public JLabel getLabelCantidad()
	{
		return this.labelCantidad;
	}
	
	public JTextField getCampoDeTextoCantidad()
	{
		return this.campoDeTextoParaCantidad;
	}
	
	public JButton getBotonCalcularRegiones()
	{
		return this.botonCalcularRegiones;
	}
	
	public String obtenerNumeroDeRegionesIngresadas()
	{
		return getCampoDeTextoCantidad().getText();
	}
	
	public JScrollPane getRegiones()
	{
		return this.regiones;
	}
	
	public JPanel getPanelRegiones()
	{
		return this.panelRegiones;
	}
	
	public JButton getBotonMostrarEnMapa()
	{
		return this.botonMostrarEnMapa;
	}
	
	public JButton getBotonGrafoOriginal()
	{
		return this.botonGrafoInicial;
	}
}
