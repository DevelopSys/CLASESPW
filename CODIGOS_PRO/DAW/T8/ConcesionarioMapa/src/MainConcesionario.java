import controller.Concesionario;
import model.Coche;

import java.util.Scanner;

public class MainConcesionario {

    public static void main(String[] args) {
        Concesionario concesionario = new Concesionario();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        do {
            scanner = new Scanner(System.in);
            System.out.println("1. Agregar coche");
            System.out.println("2. Buscar coche");
            System.out.println("3. Listar coche");
            System.out.println("4. Vender coche");
            System.out.println("5. Salir");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Indica marca");
                    String marca = scanner.next();
                    System.out.println("Indica modelo");
                    String modelo = scanner.next();
                    System.out.println("Indica cv");
                    int cv = scanner.nextInt();
                    System.out.println("Indica nBastidor");
                    String bastidor = scanner.next();
                    System.out.println("Indica precio");
                    double precio = scanner.nextDouble();
                    System.out.println("Indica color");
                    String color = scanner.next();
                    System.out.println(concesionario.agregarCoche(new Coche(marca, modelo, color, precio, bastidor, cv))
                            ? "agregado correctamente" : "No se ha podido agregar");
                }
                case 2 -> {
                    System.out.println("Indica que bastidor buscas");
                    String bastidor = scanner.next();
                    concesionario.buscaCoche(bastidor);
                }
                case 3 -> concesionario.mostrarCoches();
                case 4 -> {
                    System.out.println("Indica el coche que quieres vender");
                    String bastidor = scanner.next();
                    concesionario.venderCoche(bastidor);
                }
            }
        } while (opcion != 5);
    }
}
