public class Nodo {

    int fila;
    int columna;

    Vehiculo vehiculo;

    Nodo derecha;
    Nodo izquierda;
    Nodo arriba;
    Nodo abajo;

    public Nodo(int fila, int columna, Vehiculo vehiculo) {
        this.fila = fila;
        this.columna = columna;
        this.vehiculo = vehiculo;

        derecha = null;
        izquierda = null;
        arriba = null;
        abajo = null;
    }
}