package view;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class VistaPrincipal {

	private static final int ANCHO_FRAME = 1366;
    private static final int ALTO_FRAME = 700;
    
	private JFrame frame;
	private JPanel ventanaPrincipal;
	private PanelMapa panelMapa;
	private PanelSuperior panelSuperior;
	private PanelCentral panelCentral;
	private PanelInferior panelInferior;
	private Color colorVentanaPrincipal;
	
	public VistaPrincipal() {
		
		this.colorVentanaPrincipal = new Color(105, 55, 30);
		this.frame = new JFrame();
		this.ventanaPrincipal = new JPanel();
		this.panelMapa = new PanelMapa();
		this.panelSuperior = new PanelSuperior();
		this.panelCentral = new PanelCentral();
		this.panelInferior = new PanelInferior();
		initialize();
	}

	private void initialize() {
		
		getFrame().setVisible(true);
		
		// Ventana principal
		frame.setTitle("Diseño de regiones");
		frame.setBounds(0, 0, ANCHO_FRAME, ALTO_FRAME);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setContentPane(ventanaPrincipal);
        ventanaPrincipal.setLayout(null);
        ventanaPrincipal.setBackground(colorVentanaPrincipal);
        
        // Se añade panel mapa
        ventanaPrincipal.add(panelMapa.getPanelMapa());
        panelMapa.getPanelMapa().setBounds(720, 0, panelMapa.getAnchoPrincipal(), panelMapa.getAltoPrincipal());
        
        // Se añade panel superior
        ventanaPrincipal.add(panelSuperior.getPrincipal());
        panelSuperior.getPrincipal().setBounds(10, 40, panelSuperior.getAnchoPrincipal(), panelSuperior.getAltoPrincipal());
        
        // Se añade panel central
        ventanaPrincipal.add(panelCentral.getPrincipal());
        panelCentral.getPrincipal().setBounds(10, 135, panelCentral.getAnchoPrincipal(), panelCentral.getAltoPrincipal());
        
        // Se añade panel inferior
        ventanaPrincipal.add(panelInferior.getPrincipal());
        panelInferior.getPrincipal().setBounds(10, 440, panelInferior.getAnchoPrincipal(), panelInferior.getAltoPrincipal());
        
        ImageIcon icono = new ImageIcon("src/view/icon.png");
        frame.setIconImage(icono.getImage());
        
	}
	
	public JFrame getFrame()
	{
		return frame;
	}
	
	public PanelCentral getPanelCentral()
	{
		return panelCentral;
	}
	
	public PanelSuperior getPanelSuperior()
	{
		return panelSuperior;
	}
	
	public PanelMapa getPanelMapa()
	{
		return panelMapa;
	}
	
	public PanelInferior getPanelInferior()
	{
		return this.panelInferior;
	}
}
