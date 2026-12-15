package controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Coche;

import java.sql.ClientInfoStatus;
import java.util.HashMap;
import java.util.Scanner;

@Getter
@Setter

public class Concesionario {

    private double caja;
    private HashMap<String, Coche> coches;


    public Concesionario() {
        coches = new HashMap<>();
    }

    public void buscaCoche(String bastidor){
        Coche buscado =coches.get(bastidor);
        if (buscado != null){
            buscado.mostrarDatos();
            return;
        }
        System.out.println("Este bastidor no se encuentra en el sistema");
    }
    public boolean agregarCoche(Coche coche) {
        // esta la lista?
        boolean estaCoche = coches.containsKey(coche.getNBastidor());
        if (estaCoche) {
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("El bastidor está registrado. Quieres sobreescribir los datos ");
                boolean guardar = scanner.nextBoolean();
                if (guardar) {
                     coches.put(coche.getNBastidor(), coche);
                     return true;
                }
                return false;
                // scanner.close();
            }
        }

        coches.put(coche.getNBastidor(), coche);
        return true;
    }
    public void mostrarCoches(){

        if(coches.isEmpty()){
            System.out.println("no hay coches en el concesionario");
        } else{
            for ( Coche coche : coches.values()) {
                coche.mostrarDatos();
            }
        }


    }
    public void venderCoche(String bastidor){
        if(coches.containsKey(bastidor)){
            caja += coches.remove(bastidor).getPrecio();
            System.out.println("El concesionario lleva en ventas "+caja);
            return;
        }
        System.out.println("No se puede efectuar la venta");
    }
}
