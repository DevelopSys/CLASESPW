package controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import model.Coche;

import java.util.HashMap;

@Getter
@Setter

public class Concesionario {
    private HashMap<Integer, Coche> coches;
    private double caja;

    public Concesionario() {
        coches = new HashMap<>();
    }


    public void buscarCoche(Integer bastidor){
        if (coches.containsKey(bastidor)){
            coches.get(bastidor).mostrarDatos();
        } else {
            System.out.println("Bastidor no registrado");
        }
    }
    public void venderCoche(Integer bastidor){
        if(coches.containsKey(bastidor)){
            caja += coches.remove(bastidor).getPrecio();
            System.out.println("La caja acumulada en el concesionario es "+caja);
        } else {
            System.out.println("No esta el bastidor en la lista");
        }
    }

    public void getAllCoches(){
        if (coches.isEmpty()){
            System.out.println("No hay datos que listar");
        } else {
            for (Coche item: coches.values()) {
                item.mostrarDatos();;
            }
        }
    }
    public boolean addCoche(Coche coche){
        // el coche que estaba asociado a esa clave
            // si no tenias ningun mapeo -> null

        if(coches.containsKey(coche.getNBastidor())){
            System.out.println("no se puede asociar este bastidor");
            return false;
        }
        coches.put(coche.getNBastidor(),coche);
        return true;
    }
}
