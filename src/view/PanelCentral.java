package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import model.Provincia;

public class PanelCentral {
	
	private JPanel principal, panelProvincias;
	private JScrollPane selectorDeProvincias;
	private JButton botonAgregarVerticeAMapa, botonQuitarVerticeDeMapa, 
		botonAgregarArista, botonEliminarArista, botonMostrarNombreProvincia, botonOcultarNombreProvincia;
	private JLabel infoSobreAristas, labelPeso;
	private JTextField campoDeTextoParaPeso;
	private ArrayList<JCheckBox> checksProvincias;
	private int anchoPrincipal, altoPrincipal;
	private Color colorPanelPrincipal, colorBotones;
	
	
	public PanelCentral()
	{
		this.setPrincipal(new JPanel());
		
		this.panelProvincias = new JPanel();
		
		this.selectorDeProvincias = new JScrollPane();
		this.checksProvincias = new ArrayList<JCheckBox>();
		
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
		this.selectorDeProvincias.setViewportView(panelProvincias);
	    this.selectorDeProvincias.setBounds(0, 0, 235, 200);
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
		this.campoDeTextoParaPeso.setBounds(45, 235, 40, 30);
		this.campoDeTextoParaPeso.setBackground(colorBotones);
		this.campoDeTextoParaPeso.setFont(new Font("Arial", Font.BOLD, 13));
	}

	public void aplicarProvincias(ArrayList<Provincia> provincias) {

	    this.panelProvincias.removeAll();
	    this.checksProvincias.clear();

	    JLabel titulo = new JLabel("Seleccionar provincias:");
	    this.panelProvincias.add(titulo);

	    JCheckBox seleccionarTodas = agregarCheckBoxSeleccionarTodas();

	    for(Provincia prov : provincias)
	    {
	        JCheckBox checkProvincia = new JCheckBox(prov.getNombre());

	        checkProvincia.setOpaque(false);
	        this.checksProvincias.add(checkProvincia);
	        this.panelProvincias.add(checkProvincia);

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

	    this.panelProvincias.revalidate();
	    this.panelProvincias.repaint();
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
	}
	
	public void configurarBotonQuitarVertice()
	{
		this.botonQuitarVerticeDeMapa.setText("Eliminar vertice");
		this.botonQuitarVerticeDeMapa.setBounds(260, 60, 140, 30);
		this.botonQuitarVerticeDeMapa.setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	public void configurarBotonAgregarArista()
	{
		this.botonAgregarArista.setText("Agregar arista");
		this.botonAgregarArista.setBounds(100, 235, 140, 30);
		this.botonAgregarArista.setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	public void configurarBotonEliminarArista()
	{
		this.botonEliminarArista.setText("Eliminar arista");
		this.botonEliminarArista.setBounds(260, 235, 140, 30);
		this.botonEliminarArista.setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	public void configurarBotonMostrarNombreProvincia()
	{
		this.botonMostrarNombreProvincia.setText("Mostrar nombre");
		this.botonMostrarNombreProvincia.setBounds(260, 110, 140, 30);
		this.botonMostrarNombreProvincia.setFont(new Font("Segoe Print", Font.BOLD, 12));
	}
	
	public void configurarBotonOcultarNombreProvincia()
	{
		this.botonOcultarNombreProvincia.setText("Ocultar nombre");
		this.botonOcultarNombreProvincia.setBounds(260, 160, 140, 30);
		this.botonOcultarNombreProvincia.setFont(new Font("Segoe Print", Font.BOLD, 12));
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
	
	public JScrollPane getScrollPane()
	{
		return this.selectorDeProvincias;
	}

}
