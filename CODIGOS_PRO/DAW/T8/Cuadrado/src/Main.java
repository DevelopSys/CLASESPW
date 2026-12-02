public class Main {

    static int[][] cuadrado = new int[3][3];

    public static void main(String[] args) {


        do {
            rellenarCuadrado();
        } while (!esMagico());

        mostrarCuadrado();
    }

    public static boolean esMagico() {

        // guarda el magico
        int magico = 0;
        for (int i = 0; i < cuadrado.length; i++) {
            magico += cuadrado[i][0];
        }
        /*
        1 2 3
        3 1 2
        2 3 1
        12
         */

        // cuenta si las filas son magicas
        for (int[] row : cuadrado) {
            int comprobarMagico = 0;
            for (int item : row) {
                comprobarMagico += item;
            }
            if (comprobarMagico != magico)
                return false;
        }
        /*
        1 2 3
        3 1 2
        2 3 1
        12
        i=2
         */
        // cuenta si las columnas son magicas
        for (int i = 0; i < cuadrado.length; i++) {
            int comprobarMagico = 0;
            for (int j = 0; j < cuadrado[i].length; j++) {
                comprobarMagico += cuadrado[j][i];
            }
            if (comprobarMagico != magico)
                return false;
        }

        // diagonal 1 magica
        /*
        1 2 3
        3 1 2
        2 3 1
        12
         */
        int comprobarMagico = 0;
        for (int i = 0; i < cuadrado.length; i++) {
            comprobarMagico += cuadrado[i][i];
        }
        if (comprobarMagico != magico)
            return false;

        // diagonal 2 magica
        /*
        1 2 3
        3 1 2
        2 3 1
        02 OK
        11 OK
        20 OK
         */
        comprobarMagico = 0;
        for (int i = 0; i < cuadrado.length; i++) {
            comprobarMagico += cuadrado[i][cuadrado.length - 1 - i];
        }
        if (comprobarMagico == magico)
            return false;

        return comprobarMagico == magico;
    }

    public static void rellenarCuadrado() {
        for (int i = 0; i < cuadrado.length; i++) {
            for (int j = 0; j < cuadrado[i].length; j++) {
                int aleaotrio;
                do {
                    aleaotrio = (int) (Math.random() * 10) + 1;
                } while (buscarRepetido(aleaotrio));
                cuadrado[i][j] = aleaotrio;
            }
        }
    }

    public static boolean buscarRepetido(int item) {

        for (int[] row : cuadrado) {
            for (int col : row) {
                if (col == item)
                    return true;
            }
        }
        return false;
    }

    public static void mostrarCuadrado() {
        for (int[] row : cuadrado) {
            for (int col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }


}
