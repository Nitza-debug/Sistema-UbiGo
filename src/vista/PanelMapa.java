package vista;

import modelo.Camino;
import modelo.Lugar;
import modelo.MapaUbiGO;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelMapa extends JPanel {
    private MapaUbiGO mapaActual;
    private List<Camino> rutaCalculada;

    public PanelMapa() {
        setBackground(Color.WHITE);
    }

    // Método para cargar el grafo base
    public void dibujarGrafo(MapaUbiGO mapa) {
        this.mapaActual = mapa;
        repaint();
    }

    // Método para sobreescribir el grafo con la ruta óptima
    public void resaltarRuta(List<Camino> ruta) {
        this.rutaCalculada = ruta;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (mapaActual != null) {
            // 1. Dibujar todos los caminos
            g2d.setColor(Color.LIGHT_GRAY);
            g2d.setStroke(new BasicStroke(2));
            for (Camino c : mapaActual.getCaminos()) {
                Lugar o = c.getOrigen();
                Lugar d = c.getDestino();
                g2d.drawLine(o.getCoordX(), o.getCoordY(), d.getCoordX(), d.getCoordY());
            }

            // 2. Dibujar la ruta resaltada (si existe)
            if (rutaCalculada != null && !rutaCalculada.isEmpty()) {
                g2d.setColor(Color.BLUE);
                g2d.setStroke(new BasicStroke(4));
                for (Camino c : rutaCalculada) {
                    Lugar o = c.getOrigen();
                    Lugar d = c.getDestino();
                    g2d.drawLine(o.getCoordX(), o.getCoordY(), d.getCoordX(), d.getCoordY());
                }
            }

            //3. Dibujar etiquetas de texto sobre las aristas (escaleras, rampas) ---
            g2d.setFont(new Font("Arial", Font.PLAIN, 11));
            for (Camino c : mapaActual.getCaminos()) {
                Lugar o = c.getOrigen();
                Lugar d = c.getDestino();
                
                // Evitar dibujar etiquetas duplicadas en aristas bidireccionales
                if (o.getNombre().compareTo(d.getNombre()) > 0) {
                    continue;
                }

                int midX = (o.getCoordX() + d.getCoordX()) / 2;
                int midY = (o.getCoordY() + d.getCoordY()) / 2;

                // Construir el texto según los atributos del camino
                StringBuilder info = new StringBuilder(String.format("%.0fm", c.getDistancia()));
                if (c.isTieneEscaleras()) info.append(" [Escaleras]");
                if (c.isTieneRampa()) info.append(" [Rampa]");
                if (c.getEstadoSuelo().equalsIgnoreCase("bacheado")) info.append(" [Bacheado]");
                
                if (c.getEstadoSuelo().equalsIgnoreCase("liso") && !c.isTieneEscaleras() && !c.isTieneRampa()) {
                info.append(" - pavimento liso");
                }

                // Dibujar un pequeño fondo blanco para que se lea sobre la línea
                g2d.setColor(new Color(255, 255, 255, 220));
                int txtWidth = g2d.getFontMetrics().stringWidth(info.toString());
                g2d.fillRect(midX - (txtWidth / 2) - 2, midY - 10, txtWidth + 4, 14);

                // Dibujar el texto
                g2d.setColor(Color.DARK_GRAY);
                g2d.drawString(info.toString(), midX - (txtWidth / 2), midY + 2);
            }

            // 4. Dibujar los lugares (nodos)
            for (Lugar l : mapaActual.getLugares()) {
                // Nodos Morados
                g2d.setColor(new Color(138, 43, 226)); 
                g2d.fillOval(l.getCoordX() - 15, l.getCoordY() - 15, 30, 30);
                
                g2d.setColor(Color.BLACK); 
                
                // Desplazamiento condicional de texto
                int offsetX = -20; 
                int offsetY = -20; 
                
                String nombreLugar = l.getNombre().trim();

                if (nombreLugar.equalsIgnoreCase("Entrada Principal")) {
                    offsetX = -40; 
                    offsetY = 30;  
                } else if (nombreLugar.equalsIgnoreCase("Módulo Ingeniería") || nombreLugar.equalsIgnoreCase("Modulo-Ingenieria")) {
                    offsetX = -25; 
                    offsetY = 30;  
                }
                
                g2d.drawString(l.getNombre(), l.getCoordX() + offsetX, l.getCoordY() + offsetY);
            }
        }
    }
}