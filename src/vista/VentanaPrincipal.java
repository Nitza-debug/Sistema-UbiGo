package vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private PanelMapa panelMapa;
    private PanelControles panelControles; 

    public VentanaPrincipal() {
        setTitle("UbiGO - Buscador de Rutas Accesibles");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        panelMapa = new PanelMapa();
        panelControles = new PanelControles(); 

        // Se crea y se añade el título superior
        JLabel lblTitulo = new JLabel("Sistema UbiGO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        
       
        lblTitulo.setOpaque(true); 
        lblTitulo.setBackground(new Color(138, 43, 226)); // Fondo Violeta
        lblTitulo.setForeground(Color.WHITE);
        
        
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(lblTitulo, BorderLayout.NORTH);

        add(panelMapa, BorderLayout.CENTER);
        add(panelControles, BorderLayout.EAST); 
    }

    public PanelMapa getPanelMapa() {
        return panelMapa;
    }

    public PanelControles getPanelControles() {
        return panelControles;
    }

    public void mostrarVentana() {
        setVisible(true);
    }
}