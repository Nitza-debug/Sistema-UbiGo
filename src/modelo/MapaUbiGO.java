package modelo;

import java.util.ArrayList;
import java.util.List;

public class MapaUbiGO {
    private List<Lugar> lugares;
    private List<Camino> caminos;

    public MapaUbiGO() {
        this.lugares = new ArrayList<>();
        this.caminos = new ArrayList<>();
    }

    // Método para registrar un nuevo nodo en el sistema
    public void agregarLugar(Lugar lugar) {
        if (!lugares.contains(lugar)) {
            lugares.add(lugar);
        }
    }

    // Método para registrar una nueva conexión
    public void agregarCamino(Camino camino) {
        if (!caminos.contains(camino)) {
            caminos.add(camino);
        }
    }

    public List<Lugar> getLugares() {
        return lugares;
    }

    public List<Camino> getCaminos() {
        return caminos;
    }

    // Método crucial para que el Algoritmo de Dijkstra sepa qué rutas salen de un nodo específico
    public List<Camino> obtenerCaminosDeLugar(Lugar origen) {
        List<Camino> caminosAdyacentes = new ArrayList<>();
        for (Camino c : caminos) {
            if (c.getOrigen().equals(origen)) {
                caminosAdyacentes.add(c);
            }
        }
        return caminosAdyacentes;
    }
}