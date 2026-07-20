package controlador;

import modelo.CalculadorDijkstra;
import modelo.Camino;
import modelo.Lugar;
import modelo.MapaUbiGO;
import vista.VentanaPrincipal;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ControladorUbiGO {
    private MapaUbiGO mapa;
    private VentanaPrincipal vista;
    private CalculadorDijkstra calculador;

    public ControladorUbiGO(MapaUbiGO mapa, VentanaPrincipal vista) {
        this.mapa = mapa;
        this.vista = vista;
        this.calculador = new CalculadorDijkstra();

        inicializarControlador();
    }

    private void inicializarControlador() {
        // Llenamos los selectores visuales con los nodos reales del mapa
        vista.getPanelControles().cargarLugares(mapa.getLugares());

        // Mandamos a dibujar el grafo base estático
        vista.getPanelMapa().dibujarGrafo(mapa);

        // Le decimos al botón qué hacer cuando le hagan clic
        vista.getPanelControles().agregarListenerBtnCalcular(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                manejarEventoCalcular();
            }
        });
    }

    private void manejarEventoCalcular() {
        Lugar origen = vista.getPanelControles().getOrigenSeleccionado();
        Lugar destino = vista.getPanelControles().getDestinoSeleccionado();
        String discapacidad = vista.getPanelControles().getDiscapacidadSeleccionada();

        if (origen.equals(destino)) {
            JOptionPane.showMessageDialog(vista, "El origen y el destino no pueden ser el mismo lugar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Ejecutamos el algoritmo
        List<Camino> rutaOptima = calculador.calcularRutaAccesible(mapa, origen, destino, discapacidad);

        if (rutaOptima.isEmpty()) {
            JOptionPane.showMessageDialog(vista, 
                "No existe una ruta accesible para el perfil '" + discapacidad + "' entre estos puntos.", 
                "Ruta Bloqueada", JOptionPane.ERROR_MESSAGE);
            vista.getPanelMapa().resaltarRuta(null); 
        } else {
            // Repintar el mapa con la línea resaltada
            vista.getPanelMapa().resaltarRuta(rutaOptima);
        }
    }

    public void iniciarAplicacion() {
        vista.mostrarVentana();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 1. Instanciar el Grafo
        MapaUbiGO mapaCampus = new MapaUbiGO();

        // 2. Crear Nodos con nomenclatura clara y distribución espacial armónica
        Lugar entrada = new Lugar("A", "Entrada Principal", 80, 250);
        Lugar plaza = new Lugar("B", "Plaza Central", 280, 250);
        Lugar cafeteria = new Lugar("C", "Cafetería", 220, 90);
        Lugar biblioteca = new Lugar("D", "Biblioteca", 480, 90);
        Lugar modIng = new Lugar("E", "Módulo Ingeniería", 220, 410);
        Lugar admin = new Lugar("F", "Administración", 480, 410);

        mapaCampus.agregarLugar(entrada);
        mapaCampus.agregarLugar(plaza);
        mapaCampus.agregarLugar(cafeteria);
        mapaCampus.agregarLugar(biblioteca);
        mapaCampus.agregarLugar(modIng);
        mapaCampus.agregarLugar(admin);

        // 3. Crear Aristas Bidireccionales basadas en las restricciones de terreno de la imagen
        // Parámetros: (origen, destino, distancia, tieneRampa, tieneEscaleras, estadoSuelo)
        
        // A (Entrada) - B (Plaza) : Pavimento liso 60m
        mapaCampus.agregarCamino(new Camino(entrada, plaza, 60.0, false, false, "liso"));
        mapaCampus.agregarCamino(new Camino(plaza, entrada, 60.0, false, false, "liso"));

        // A (Entrada) - C (Cafetería) : Escaleras 25m
        mapaCampus.agregarCamino(new Camino(entrada, cafeteria, 25.0, false, true, "liso"));
        mapaCampus.agregarCamino(new Camino(cafeteria, entrada, 25.0, false, true, "liso"));

        // C (Cafetería) - B (Plaza) : Rampa 70m
        mapaCampus.agregarCamino(new Camino(cafeteria, plaza, 70.0, true, false, "liso"));
        mapaCampus.agregarCamino(new Camino(plaza, cafeteria, 70.0, true, false, "liso"));

        // C (Cafetería) - D (Biblioteca) : Rampa 30m
        mapaCampus.agregarCamino(new Camino(cafeteria, biblioteca, 30.0, true, false, "liso"));
        mapaCampus.agregarCamino(new Camino(biblioteca, cafeteria, 30.0, true, false, "liso"));

        // B (Plaza) - D (Biblioteca) : Bacheado 80m
        mapaCampus.agregarCamino(new Camino(plaza, biblioteca, 80.0, false, false, "bacheado"));
        mapaCampus.agregarCamino(new Camino(biblioteca, plaza, 80.0, false, false, "bacheado"));

        // D (Biblioteca) - F (Administración) : Escaleras 40m
        mapaCampus.agregarCamino(new Camino(biblioteca, admin, 40.0, false, true, "liso"));
        mapaCampus.agregarCamino(new Camino(admin, biblioteca, 40.0, false, true, "liso"));

        // B (Plaza) - F (Administración) : Bacheado 60m
        mapaCampus.agregarCamino(new Camino(plaza, admin, 60.0, false, false, "bacheado"));
        mapaCampus.agregarCamino(new Camino(admin, plaza, 60.0, false, false, "bacheado"));

        // F (Administración) - E (Módulo Ingeniería) : Rampa 40m
        mapaCampus.agregarCamino(new Camino(admin, modIng, 40.0, true, false, "liso"));
        mapaCampus.agregarCamino(new Camino(modIng, admin, 40.0, true, false, "liso"));

        // B (Plaza) - E (Módulo Ingeniería) : Rampa 30m
        mapaCampus.agregarCamino(new Camino(plaza, modIng, 30.0, true, false, "liso"));
        mapaCampus.agregarCamino(new Camino(modIng, plaza, 30.0, true, false, "liso"));

        // 4. Arrancar aplicación
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ControladorUbiGO controlador = new ControladorUbiGO(mapaCampus, ventana);
            controlador.iniciarAplicacion();
        });
    }
}

