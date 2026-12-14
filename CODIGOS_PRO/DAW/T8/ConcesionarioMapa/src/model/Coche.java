package model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter

public class Coche {

    private String marca, modelo;
    private String color;
    private double precio;
    private String nBastidor;
    private int cv;

    public void mostrarDatos(){
        System.out.println("Marca "+marca);
        System.out.println("Modelo "+modelo);
        System.out.println("Precio "+precio);
    }
}
