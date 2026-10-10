package view;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;

public class PanelSuperior {
	
	private JPanel principal;
	private JComboBox<String> selectorDePais;
	private JButton botonSeleccionar;
	private int anchoPrincipal, altoPrincipal;
	private Color colorPanelPrincipal, colorComboBox;
	
	public PanelSuperior()
	{
		this.setPrincipal(new JPanel());
		this.principal.setLayout(null);
       
        this.anchoPrincipal = 700;
        this.altoPrincipal = 70;
        this.colorPanelPrincipal = new Color(190, 125, 65);
        this.colorComboBox = new Color(245, 220, 170);
        
        this.selectorDePais = new JComboBox<String>();
        this.botonSeleccionar = new BotonRedondeado();
        
        crearPanelSuperior();
	}
	
	private void crearPanelSuperior()
	{
		getPrincipal().setSize(anchoPrincipal, altoPrincipal);
		getPrincipal().setBackground(colorPanelPrincipal);
		
		configurarComboBoxSelectorDePais();
		configurarBotonSeleccionar();
		
		getPrincipal().add(selectorDePais);
		getPrincipal().add(botonSeleccionar);
		
	}
	
	private void configurarComboBoxSelectorDePais()
	{
		getSelectorDePais().setBounds(0, 0, anchoPrincipal/2, 30);
		getSelectorDePais().setBackground(colorComboBox);
		
		getSelectorDePais().addItem("Seleccione un país");
		getSelectorDePais().addItem("Argentina");
		getSelectorDePais().addItem("Australia");
		getSelectorDePais().addItem("Bolivia");
		getSelectorDePais().addItem("Cuba");
		getSelectorDePais().addItem("Estados Unidos");
		getSelectorDePais().addItem("Francia");
		getSelectorDePais().addItem("Honduras");
		getSelectorDePais().addItem("Inglaterra");
		getSelectorDePais().addItem("Islandia");
		getSelectorDePais().addItem("Italia");
		getSelectorDePais().addItem("Madagascar");
		getSelectorDePais().addItem("Marruecos");
		getSelectorDePais().addItem("Noruega");
		getSelectorDePais().addItem("Nueva Zelanda");
		getSelectorDePais().addItem("Portugal");
		getSelectorDePais().addItem("Sudáfrica");
		getSelectorDePais().addItem("Suecia");
		getSelectorDePais().addItem("Uruguay");
		
	}
	private void configurarBotonSeleccionar()
	{
		getBotonSeleccionar().setBounds(570, 40, 130, 30);
		getBotonSeleccionar().setText("Seleccionar");
		getBotonSeleccionar().setFont(new Font("Segoe Print", Font.BOLD, 16));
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
	
	public JComboBox<String> getSelectorDePais()
	{
		return this.selectorDePais;
	}
	
	public JButton getBotonSeleccionar()
	{
		return botonSeleccionar;
	}
	
	public String getPaisSeleccionado()
	{
		return (String) getSelectorDePais().getSelectedItem();
	}

}
