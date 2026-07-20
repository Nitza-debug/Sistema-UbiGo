package modelo;

import java.util.*;

public class CalculadorDijkstra {

    public List<Camino> calcularRutaAccesible(MapaUbiGO mapa, Lugar origen, Lugar destino, String discapacidad) {
        Map<Lugar, Double> distancias = new HashMap<>();
        Map<Lugar, Camino> predecesores = new HashMap<>();
        PriorityQueue<Lugar> cola = new PriorityQueue<>(Comparator.comparing(distancias::get));

        // Inicialización
        for (Lugar l : mapa.getLugares()) {
            distancias.put(l, Double.MAX_VALUE);
        }
        distancias.put(origen, 0.0);
        cola.add(origen);

        while (!cola.isEmpty()) {
            Lugar actual = cola.poll();

            if (actual.equals(destino)) {
                break; // Se alcanzó el destino
            }

            for (Camino camino : mapa.obtenerCaminosDeLugar(actual)) {
                Lugar vecino = camino.getDestino();
                double pesoDinamico = evaluarPesoDinamico(camino, discapacidad);

                // Si el peso es máximo, significa que el camino es inaccesible
                if (pesoDinamico == Double.MAX_VALUE) {
                    continue; 
                }

                double nuevaDistancia = distancias.get(actual) + pesoDinamico;

                if (nuevaDistancia < distancias.get(vecino)) {
                    cola.remove(vecino);
                    distancias.put(vecino, nuevaDistancia);
                    predecesores.put(vecino, camino);
                    cola.add(vecino);
                }
            }
        }

        return construirRuta(predecesores, origen, destino);
    }

    // En el código que se dio como ejemplo, este método asigna bloqueos absolutos según la condición
    private double evaluarPesoDinamico(Camino camino, String discapacidad) {
        double peso = camino.getDistancia();

        if (discapacidad.equals("Poca visión")) {
            // Restricción: No puede pasar por terreno bacheado
            if (camino.getEstadoSuelo().equals("bacheado")) {
                return Double.MAX_VALUE; 
            }
        } 
        else if (discapacidad.equals("Muletas")) { 
            // Restricción: No puede pasar por terreno bacheado ni escaleras
            if (camino.getEstadoSuelo().equals("bacheado") || camino.isTieneEscaleras()) {
                return Double.MAX_VALUE;
            }
        } 
        else if (discapacidad.equals("Silla de ruedas")) {
            // Restricción: No puede pasar por terreno bacheado ni escaleras
            if (camino.getEstadoSuelo().equals("bacheado") || camino.isTieneEscaleras()) {
                return Double.MAX_VALUE; 
            }
        }
        
        // Si es "Sin restricciones", devuelve la distancia base intacta
        return peso;
    }

    private List<Camino> construirRuta(Map<Lugar, Camino> predecesores, Lugar origen, Lugar destino) {
        List<Camino> ruta = new ArrayList<>();
        Lugar pasoActual = destino;

        while (predecesores.containsKey(pasoActual)) {
            Camino c = predecesores.get(pasoActual);
            ruta.add(c);
            pasoActual = c.getOrigen();
        }
        Collections.reverse(ruta);
        return ruta;
    }
}