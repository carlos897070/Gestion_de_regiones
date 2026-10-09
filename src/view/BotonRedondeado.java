package view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;

public class BotonRedondeado extends JButton {

    private Color colorNormal = new Color(105, 55, 30);
    private Color colorHover = new Color(130, 75, 45);
    private Color colorPresionado = new Color(85, 40, 20);

    public BotonRedondeado() {
        //super(texto);

        setForeground(Color.WHITE);
        setBackground(colorNormal);

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);

        setBorder(new EmptyBorder(10, 20, 10, 20));

        setOpaque(false);

        // Efecto al pasar el mouse
        addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                setBackground(colorHover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                setBackground(colorNormal);
            }

            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                setBackground(colorPresionado);
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                if (contains(e.getPoint())) {
                    setBackground(colorHover);
                } else {
                    setBackground(colorNormal);
                }
            }
        });
    }


	@Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();

        // Sombra
        g2.setColor(new Color(0, 0, 0, 50));
        g2.fillRoundRect(2, 3, ancho - 2, alto - 2, 20, 20);

        // Botón
        g2.setColor(getBackground());

        g2.fillRoundRect(0, 0, ancho - 3, alto - 3, 20, 20);

        g2.dispose();

        super.paintComponent(g);
    }
	
    public Color getColorNormal() {
		return colorNormal;
	}

	public void setColorNormal(Color colorNormal) {
		this.colorNormal = colorNormal;
	}

	public Color getColorHover() {
		return colorHover;
	}

	public void setColorHover(Color colorHover) {
		this.colorHover = colorHover;
	}

	public Color getColorPresionado() {
		return colorPresionado;
	}

	public void setColorPresionado(Color colorPresionado) {
		this.colorPresionado = colorPresionado;
	}
}