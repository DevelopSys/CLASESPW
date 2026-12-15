import controller.Concesionario;
import model.Coche;

import java.util.Scanner;

public class MainConcesionario {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Concesionario concesionario = new Concesionario();
        String marca, modelo, color;
        int bastidor, precio, cv;
        int opcion = 0;
        do {

            System.out.println("1. Agregar coche");
            System.out.println("2. Listar coches");
            System.out.println("3. Vender coche");
            System.out.println("Que quieres hacer");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Indica la marca");
                    marca = scanner.next();
                    System.out.println("Indica la modelo");
                    modelo = scanner.next();
                    System.out.println("Indica la color");
                    color = scanner.next();
                    System.out.println("Indica la cv");
                    cv = scanner.nextInt();
                    System.out.println("Indica el precio");
                    precio = scanner.nextInt();
                    System.out.println("Indica bastidor");
                    bastidor = scanner.nextInt();
                    boolean resultado = concesionario.addCoche(new Coche(marca,modelo,cv,color,bastidor,precio));
                    System.out.println(resultado ? "Agregado correctamente" : "Fallo en el proceso");
                    /*Coche agregadoResultante = concesionario.addCoche(new Coche(marca,modelo,cv,color,precio,bastidor));
                    if(agregadoResultante != null){
                        System.out.println("Coche agregado correctamente, has modificado a: ");
                        agregadoResultante.mostrarDatos();
                    } else{
                        System.out.println("Agregado correctamente");
                    }*/
                }
                case 2 -> concesionario.getAllCoches();
                case 3 -> {
                    System.out.println("Que coche quires vender");
                    bastidor = scanner.nextInt();
                    concesionario.venderCoche(bastidor);
                }
            }
        } while (opcion != 5);

    }
}
