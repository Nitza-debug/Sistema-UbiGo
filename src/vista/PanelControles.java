package vista;

import modelo.Lugar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class PanelControles extends JPanel {
    private JComboBox<String> comboDiscapacidad;
    private JComboBox<Lugar> comboOrigen;
    private JComboBox<Lugar> comboDestino;
    private JButton btnCalcular;
    private JButton btnCerrar; 

    public PanelControles() {
        
        setLayout(new GridLayout(9, 1, 10, 10)); 
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); 
        setPreferredSize(new Dimension(250, 0));

        // 1. Selector de Discapacidad
        add(new JLabel("Condición de movilidad:"));
        String[] discapacidades = {"Sin restricciones", "Silla de ruedas", "Muletas", "Poca visión"};
        comboDiscapacidad = new JComboBox<>(discapacidades);
        add(comboDiscapacidad);

        // 2. Selector de Origen
        add(new JLabel("Punto de Origen:"));
        comboOrigen = new JComboBox<>();
        add(comboOrigen);

        // 3. Selector de Destino
        add(new JLabel("Punto de Destino:"));
        comboDestino = new JComboBox<>();
        add(comboDestino);

        // Espacio vacío para separar
        add(new JLabel("")); 

        // 4. Botón de Cálculo (Morado corregido)
        btnCalcular = new JButton("Calcular Ruta");
        btnCalcular.setBackground(new Color(138, 43, 226));
        btnCalcular.setForeground(Color.WHITE);
        btnCalcular.setFocusPainted(false);
        // Estas dos líneas fuerzan a Java a pintar el fondo en Windows
        btnCalcular.setOpaque(true); 
        btnCalcular.setBorderPainted(false);
        add(btnCalcular);

        // 5. Botón de Cerrar Programa
        btnCerrar = new JButton("Cerrar Programa");
        btnCerrar.setBackground(new Color(220, 53, 69)); // Color rojo
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setOpaque(true);
        btnCerrar.setBorderPainted(false);
        // Acción directa para cerrar el programa
        btnCerrar.addActionListener(e -> System.exit(0));
        add(btnCerrar);
    }

    public void cargarLugares(List<Lugar> lugares) {
        comboOrigen.removeAllItems();
        comboDestino.removeAllItems();
        for (Lugar l : lugares) {
            comboOrigen.addItem(l);
            comboDestino.addItem(l);
        }
    }

    public String getDiscapacidadSeleccionada() {
        return (String) comboDiscapacidad.getSelectedItem();
    }

    public Lugar getOrigenSeleccionado() {
        return (Lugar) comboOrigen.getSelectedItem();
    }

    public Lugar getDestinoSeleccionado() {
        return (Lugar) comboDestino.getSelectedItem();
    }

    public void agregarListenerBtnCalcular(ActionListener listener) {
        btnCalcular.addActionListener(listener);
    }
}
