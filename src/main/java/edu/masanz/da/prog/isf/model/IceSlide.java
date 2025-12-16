package edu.masanz.da.prog.isf.model;

public class IceSlide {

    // TODO 01: Definicion de atributos DONE
    int curLevel;
    int[][] escenario;
    int filaJugador;
    int columnaJugador;

    public IceSlide(int altura, int anchura){
        // TODO 02: constructor 1 DONE
        escenario = new int[altura][anchura];
        filaJugador = 0;
        columnaJugador = 0;
    }

    public IceSlide(int[][] escenario){
        // TODO 03: constructor 2 DONE
        // TODO YO: La explicación no debería indicar que se utilicen los métodos privados ?
        this(escenario.length, escenario[0].length);
        clonarEscenario(escenario);
        encontrarJugador();
    }

    private void clonarEscenario(int[][] escenario) {
        // TODO 04: clonar la matriz facilitada sobre el atributo escenario DONE
        // TODO YO: no se podrías juntar el 04 y el 05 en un solo método privado ?
        for (int i = 0; i < escenario.length; i++) {
            for (int j = 0; j < escenario[0].length; j++) {
                this.escenario[i][j] = escenario[i][j];
            }
        }
    }

    private boolean encontrarJugador() {
        // TODO 05: localizar la celda tipo JUGADOR en el atributo escenario DONE
        for (int i = 0; i < escenario.length; i++) {
            for (int j = 0; j < escenario[0].length; j++) {
                if (escenario[i][j] == Celda.JUGADOR.getValor()) {
                    filaJugador = i;
                    columnaJugador = j;
                    return true;
                }
            }
        }
        return false;
    }

    public void moverJugador(int despFila, int despCol){
        // TODO 06: desplazar el jugador siguiendo las reglas indicadas DONE
        // Intenta mover al jugador en la dirección indicada.
        // TODO YO: Los valores de despfila y despcol pueden ser -1, 0 o 1 dependiendo de la dirección.
        // TODO YO: Por ejemplo, para mover hacia derecha despfila=0 y despcol=1.
        // Recuerda verificar que el movimiento no se salga del tablero.
        int nuevaFila = filaJugador + despFila;
        int nuevaColumna = columnaJugador + despCol;
        if (nuevaFila < 0 || nuevaFila >= escenario.length || nuevaColumna < 0 || nuevaColumna >= escenario[0].length) {
            return; // Fuera de los límites del tablero
        }
        // Si se desplaza contra un bloque de tipo VACIO se moverá a dicha posición.
        if (escenario[nuevaFila][nuevaColumna] == Celda.VACIO.getValor()) {
            escenario[filaJugador][columnaJugador] = Celda.VACIO.getValor();
            filaJugador = nuevaFila;
            columnaJugador = nuevaColumna;
            escenario[filaJugador][columnaJugador] = Celda.JUGADOR.getValor();
        }
        // Si se desplaza contra un bloque de tipo HIELO únicamente podrá desplazarse si el hielo ha sido desplazado.
        else if (escenario[nuevaFila][nuevaColumna] == Celda.HIELO.getValor()) {
            if (desplazarHielo(nuevaFila, nuevaColumna, despFila, despCol)) {
                // Mover al jugador a la posición del hielo
                escenario[filaJugador][columnaJugador] = Celda.VACIO.getValor();
                filaJugador = nuevaFila;
                columnaJugador = nuevaColumna;
                escenario[filaJugador][columnaJugador] = Celda.JUGADOR.getValor();
            }
        }
    }

    private boolean desplazarHielo(int filaHielo, int colHielo, int despFila, int despCol) {
        // TODO 07: desplazar el bloque de hielo siguiendo las reglas indicadas
        // Desplaza un bloque de hielo en la dirección indicada.
        // Los dos primeros parámetros representan la fila y columna dónde se encuentra el bloque de hielo y
        // los siguientes dos la orientación a la que se desplazará el bloque de hielo.
        int nuevaFila = filaHielo + despFila;
        int nuevaColumna = colHielo + despCol;
        if (nuevaFila < 0 || nuevaFila >= escenario.length || nuevaColumna < 0 || nuevaColumna >= escenario[0].length) {
            return false; // Fuera de los límites del tablero
        }
        // El hielo seguirá moviéndose mientras encuentre celdas de tipo VACIO.
        if (escenario[nuevaFila][nuevaColumna] == Celda.VACIO.getValor()) {
            // Mover el hielo a la nueva posición
            escenario[nuevaFila][nuevaColumna] = Celda.HIELO.getValor();
            escenario[filaHielo][colHielo] = Celda.VACIO.getValor();
            // Continuar desplazando el hielo en la misma dirección
            desplazarHielo(nuevaFila, nuevaColumna, despFila, despCol);
            return true;
        }
        // Si llega a una celda FUEGO, ambas desaparecen y en su lugar se genera una celda de tipo CHARCO.
        else if (escenario[nuevaFila][nuevaColumna] == Celda.FUEGO.getValor()) {
            // El hielo y el fuego desaparecen y se genera un charco
            escenario[nuevaFila][nuevaColumna] = Celda.CHARCO.getValor();
            escenario[filaHielo][colHielo] = Celda.VACIO.getValor();
            return true;
        }
        // Devuelve true si el desplazamiento ha sido posible y false en caso contrario.
        return false;
    }

    public boolean completado(){
        // TODO 08: indicar si el nivel ha sido resuelto DONE
        // Recorre toda la matriz del escenario.
        // Devuelve true si no existe ninguna celda de tipo HIELO y false en caso contrario.
        for (int i = 0; i < escenario.length; i++) {
            for (int j = 0; j < escenario[0].length; j++) {
                if (escenario[i][j] == Celda.HIELO.getValor()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int[][] getEscenario() {
        // TODO 09: devolver el objeto correspondiente DONE
        return escenario;
    }
}
