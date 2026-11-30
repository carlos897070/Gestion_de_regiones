package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

public class DialogoAviso {

    private static final Color COLOR_FONDO = new Color(190, 125, 65);
    private static final Color COLOR_BORDE = new Color(105, 55, 30);

    public static void mostrar(JFrame padre, String titulo, String mensaje) 
    {
        JDialog dialogo = new JDialog(padre, titulo, true);
        dialogo.setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout(15, 18));
        panelPrincipal.setBackground(COLOR_FONDO);
        panelPrincipal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE, 2),
                new EmptyBorder(20, 28, 18, 28)
        ));

        JLabel etiquetaMensaje = new JLabel(mensaje, UIManager.getIcon("OptionPane.warningIcon"), SwingConstants.CENTER);
        etiquetaMensaje.setIconTextGap(14);
        etiquetaMensaje.setForeground(Color.WHITE);
        etiquetaMensaje.setFont(new Font("Arial", Font.BOLD, 14));

        BotonRedondeado botonAceptar = new BotonRedondeado();
        botonAceptar.setText("Aceptar");
        botonAceptar.setFont(new Font("Segoe Print", Font.BOLD, 13));
        botonAceptar.setBorder(new EmptyBorder(4, 24, 6, 24));
        botonAceptar.setPreferredSize(new Dimension(130, 38));
        botonAceptar.addActionListener(_ -> dialogo.dispose());

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelBoton.setOpaque(false);
        panelBoton.add(botonAceptar);

        panelPrincipal.add(etiquetaMensaje, BorderLayout.CENTER);
        panelPrincipal.add(panelBoton, BorderLayout.SOUTH);

        dialogo.setContentPane(panelPrincipal);
        dialogo.getRootPane().setDefaultButton(botonAceptar);
        dialogo.pack();
        dialogo.setLocationRelativeTo(padre);
        dialogo.setVisible(true);
    }
}