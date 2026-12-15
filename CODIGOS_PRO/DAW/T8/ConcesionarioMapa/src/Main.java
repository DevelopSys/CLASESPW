import model.Coche;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Coche coche1 = new Coche("Mercedes","C300","Gris",80000,"1234A",320);
        Coche coche2 = new Coche("Audi","A6","Rojo",85000,"1234B",220);
        Coche coche3 = new Coche("Audi","A8","Negro",105000,"1234C",420);
        Coche coche4 = new Coche("Ford","Focus","Azul",35000,"1234A",120);

        /*ArrayList<Coche> lista = new ArrayList<>();
        lista.add(coche1);
        lista.add(coche2);
        lista.add(coche3);

        lista.removeIf(p->p.getCv() == 123);

        lista.get(3);

        for (Coche coche: lista) {
            if (coche.getNBastidor().equals("1234A")){

            }
        }*/
        HashMap<String,Coche> lista = new HashMap<>();
        // V,V,V,V,V,V,V
        // K,K,K,K,K,K,K

        // agregar
        lista.put(coche1.getNBastidor(),coche1);
        lista.put(coche2.getNBastidor(),coche2);
        lista.put(coche3.getNBastidor(),coche3);
        // lista.put(coche4.getNBastidor(),coche4);

        // borrar
        if (lista.containsKey("1234B")){
            // lista.remove("1234B");
        } else {
            System.out.println("No esta ese bastidor");
        }



        // modificar
        Coche cocheModificar = lista.get("1234A");
        cocheModificar.setPrecio(cocheModificar.getPrecio()+10000);
        lista.get("1234A").setPrecio(cocheModificar.getPrecio()+10000);

        // obtener -> 1
        // Coche cocheBuscar = lista.get("1234A");
        // cocheBuscar.mostrarDatos();
        lista.get("1234A").mostrarDatos();

        System.out.println("El tamaño del mapa es "+lista.size());

        // recorrer todos los elementos -> for?

        /*for (int i = 0; i < lista.size(); i++) {
            // lista.get(i);
            System.out.println("Datos");
        }*/
        /*for (Coche coche: lista) {

        }*/
        // recorer las claves
        /*for (String key : lista.keySet() ) {
            // System.out.println(key);
            Coche coche = lista.get(key);
            coche.mostrarDatos();
        }
        // recorre los valores del mapa
        for (Coche coche : lista.values()) {
            coche.mostrarDatos();
        }*/
        // recorreo el par
        for (Map.Entry<String, Coche> item: lista.entrySet()) {
            item.getValue().mostrarDatos();
        }



        /*
        C4,C2,C3
        Nº,Nº,Nº
         */
    }
}
