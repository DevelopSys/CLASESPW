package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Scanner;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Coche {
    private String marca;
    private String modelo;
    private int cv;
    private String color;
    private int nBastidor;
    private int precio;

    public Coche(String marca, String modelo, int nBastidor) {
        this.marca = marca;
        this.modelo = modelo;
        this.nBastidor = nBastidor;
    }

    public void mostrarDatos(){
        System.out.println("Marca "+marca);
        System.out.println("Modelo "+modelo);
        System.out.println("Precio "+precio);
    }



}
