package modelo;

//ARISTA

public class Camino {
    private Lugar origen;
    private Lugar destino;
    private double distancia;
    private boolean tieneRampa;
    private boolean tieneEscaleras;
    private String estadoSuelo;

    public Camino(Lugar origen, Lugar destino, double distancia, boolean tieneRampa, boolean tieneEscaleras, String estadoSuelo) {
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.tieneRampa = tieneRampa;
        this.tieneEscaleras = tieneEscaleras;
        this.estadoSuelo = estadoSuelo;
    }

    public Lugar getOrigen() {
        return origen;
    }

    public Lugar getDestino() {
        return destino;
    }

    public double getDistancia() {
        return distancia;
    }

    public boolean isTieneRampa() {
        return tieneRampa;
    }

    public boolean isTieneEscaleras() {
        return tieneEscaleras;
    }

    public String getEstadoSuelo() {
        return estadoSuelo;
    }
}