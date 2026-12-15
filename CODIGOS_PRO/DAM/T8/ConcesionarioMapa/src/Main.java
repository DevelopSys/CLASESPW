import model.Coche;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Coche coche1 = new Coche("Marcedes", "C300", 320, "Gris", 1234, 800000);
        Coche coche2 = new Coche("Audi", "A5", 220, "Rojo", 2345, 700000);
        Coche coche3 = new Coche("Ford", "Focus", 120, "Azul", 3456, 300000);
        Coche coche4 = new Coche("VW", "Tiguan", 150, "Blanco", 4567, 500000);

        HashMap<Integer, Coche> coches = new HashMap<>();
        // anadir
        coches.put(coche1.getNBastidor(), coche1);
        coches.put(coche2.getNBastidor(), coche2);
        coches.put(coche3.getNBastidor(), coche3);
        coches.put(coche4.getNBastidor(), coche4);

        /*
        C4      C2      C3
        1234    2345    3456
         */

        // eliminar
        // coches.containsKey(1234);
        /*if(coches.remove(1234) == null){
            System.out.println("No se ha borrado");
        } else {
            System.out.println("Borrado correctamente");
        }*/

        System.out.println("El tamaño de la lista es de " + coches.size());
        // obtener -> 1
        // coches.get(4567).mostrarDatos();
        // obtener todos -> for o foreach
        /*for (int i = 0; i < coches.size(); i++) {
            // coche
            // coches.get(i);
            System.out.println("Ejecucion");
        }*/

        // Recorre los valores
        /*for ( Coche item: coches.values() ) {
            item.mostrarDatos();
        }*/
        // recorre las claves
        /*for (Integer key : coches.keySet()) {
            coches.get(key).mostrarDatos();
        }*/
        // recorre el par k-v
        /*for (Map.Entry<Integer, Coche> item : coches.entrySet()) {
            item.getValue().mostrarDatos();
            // item.getKey();
        }*/


    }
}
