package modelo;
//NODO

public class Lugar {
    private String id;
    private String nombre;
    private int coordX;
    private int coordY;

    public Lugar(String id, String nombre, int coordX, int coordY) {
        this.id = id;
        this.nombre = nombre;
        this.coordX = coordX;
        this.coordY = coordY;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCoordX() {
        return coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    @Override
    public String toString() {
        return nombre;
    }
}