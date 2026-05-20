public class MatrizOrtogonal {

    private Nodo inicio;

    public MatrizOrtogonal() {
        inicio = null;
    }

    // INSERTAR
    public void insertar(int fila, int columna, Vehiculo vehiculo) {

        Nodo nuevo = new Nodo(fila, columna, vehiculo);

        // Si está vacía
        if (inicio == null) {
            inicio = nuevo;
            System.out.println("Vehiculo insertado correctamente.");
            return;
        }

        // Validar posición repetida
        Nodo existente = buscarPosicion(fila, columna);

        if (existente != null) {
            System.out.println("Ya existe un vehiculo en esa posicion.");
            return;
        }

        Nodo actual = inicio;

        while (actual != null) {

            // MISMA FILA
            if (actual.fila == fila) {

                Nodo temp = actual;

                while (temp.derecha != null) {
                    temp = temp.derecha;
                }

                temp.derecha = nuevo;
                nuevo.izquierda = temp;

                conectarVertical(nuevo);

                System.out.println("Vehiculo insertado correctamente.");
                return;
            }

            actual = actual.abajo;
        }

        // NUEVA FILA
        actual = inicio;

        while (actual.abajo != null) {
            actual = actual.abajo;
        }

        actual.abajo = nuevo;
        nuevo.arriba = actual;

        conectarHorizontal(nuevo);

        System.out.println("Vehiculo insertado correctamente.");
    }

    // BUSCAR POSICION
    private Nodo buscarPosicion(int fila, int columna) {

        Nodo filaActual = inicio;

        while (filaActual != null) {

            Nodo columnaActual = filaActual;

            while (columnaActual != null) {

                if (columnaActual.fila == fila &&
                        columnaActual.columna == columna) {

                    return columnaActual;
                }

                columnaActual = columnaActual.derecha;
            }

            filaActual = filaActual.abajo;
        }

        return null;
    }

    // CONECTAR VERTICAL
    private void conectarVertical(Nodo nuevo) {

        Nodo filaActual = inicio;

        while (filaActual != null) {

            Nodo columnaActual = filaActual;

            while (columnaActual != null) {

                if (columnaActual.columna == nuevo.columna &&
                        columnaActual.fila != nuevo.fila) {

                    Nodo temp = columnaActual;

                    while (temp.abajo != null) {
                        temp = temp.abajo;
                    }

                    temp.abajo = nuevo;
                    nuevo.arriba = temp;

                    return;
                }

                columnaActual = columnaActual.derecha;
            }

            filaActual = filaActual.abajo;
        }
    }

    // CONECTAR HORIZONTAL
    private void conectarHorizontal(Nodo nuevo) {

        Nodo filaActual = inicio;

        while (filaActual != null) {

            Nodo columnaActual = filaActual;

            while (columnaActual != null) {

                if (columnaActual.fila == nuevo.fila &&
                        columnaActual.columna != nuevo.columna) {

                    Nodo temp = columnaActual;

                    while (temp.derecha != null) {
                        temp = temp.derecha;
                    }

                    temp.derecha = nuevo;
                    nuevo.izquierda = temp;

                    return;
                }

                columnaActual = columnaActual.derecha;
            }

            filaActual = filaActual.abajo;
        }
    }

    // MOSTRAR
    public void mostrar() {

        if (inicio == null) {
            System.out.println("La matriz esta vacia.");
            return;
        }

        Nodo filaActual = inicio;

        while (filaActual != null) {

            Nodo columnaActual = filaActual;

            while (columnaActual != null) {

                System.out.println(
                        "[" + columnaActual.fila + "][" + columnaActual.columna + "] -> "
                                + columnaActual.vehiculo
                );

                columnaActual = columnaActual.derecha;
            }

            filaActual = filaActual.abajo;
        }
    }

    // BUSCAR
    public void buscar(String dato) {

        boolean encontrado = false;

        Nodo filaActual = inicio;

        while (filaActual != null) {

            Nodo columnaActual = filaActual;

            while (columnaActual != null) {

                Vehiculo v = columnaActual.vehiculo;

                if (
                        v.getPlaca().equalsIgnoreCase(dato)
                                || v.getColor().equalsIgnoreCase(dato)
                                || v.getLinea().equalsIgnoreCase(dato)
                                || String.valueOf(v.getModelo()).equals(dato)
                                || v.getPropietario().equalsIgnoreCase(dato)
                ) {

                    System.out.println(
                            "Encontrado en [" +
                                    columnaActual.fila +
                                    "][" +
                                    columnaActual.columna +
                                    "]"
                    );

                    System.out.println(v);

                    encontrado = true;
                }

                columnaActual = columnaActual.derecha;
            }

            filaActual = filaActual.abajo;
        }

        if (!encontrado) {
            System.out.println("Vehiculo no encontrado.");
        }
    }

    // ELIMINAR
    public void eliminar(String placa) {

        Nodo filaActual = inicio;

        while (filaActual != null) {

            Nodo actual = filaActual;

            while (actual != null) {

                if (actual.vehiculo.getPlaca().equalsIgnoreCase(placa)) {

                    // izquierda
                    if (actual.izquierda != null) {
                        actual.izquierda.derecha = actual.derecha;
                    }

                    // derecha
                    if (actual.derecha != null) {
                        actual.derecha.izquierda = actual.izquierda;
                    }

                    // arriba
                    if (actual.arriba != null) {
                        actual.arriba.abajo = actual.abajo;
                    }

                    // abajo
                    if (actual.abajo != null) {
                        actual.abajo.arriba = actual.arriba;
                    }

                    // si es inicio
                    if (actual == inicio) {

                        if (actual.derecha != null) {
                            inicio = actual.derecha;
                        } else {
                            inicio = actual.abajo;
                        }
                    }

                    System.out.println("Vehiculo eliminado.");
                    return;
                }

                actual = actual.derecha;
            }

            filaActual = filaActual.abajo;
        }

        System.out.println("Vehiculo no encontrado.");
    }
}