package controller;

import model.Alumno;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;
import java.util.function.Consumer;

public class Colegio {

    private ArrayList<Alumno> alumnos;

    public Colegio() {
        alumnos = new ArrayList<>();
        alumnos.add(new Alumno("Lucía", "García", "lucia.garcia@example.com", "00000001A", 8.5));
        alumnos.add(new Alumno("Hugo", "Martínez", "hugo.martinez@example.com", "00000002B", 6.7));
        alumnos.add(new Alumno("Martina", "López", "martina.lopez@example.com", "00000003C", 9.2));
        alumnos.add(new Alumno("Daniel", "Sánchez", "daniel.sanchez@example.com", "00000004D", 4.3));
        alumnos.add(new Alumno("Sofía", "Pérez", "sofia.perez@example.com", "00000005E", 7.8));
        alumnos.add(new Alumno("Pablo", "Gómez", "pablo.gomez@example.com", "00000006F", 5.0));
        alumnos.add(new Alumno("Valeria", "Fernández", "valeria.fernandez@example.com", "00000007G", 8.9));
        alumnos.add(new Alumno("Alejandro", "Díaz", "alejandro.diaz@example.com", "00000008H", 3.6));
        alumnos.add(new Alumno("Paula", "Ruiz", "paula.ruiz@example.com", "00000009I", 6.2));
        alumnos.add(new Alumno("Álvaro", "Moreno", "alvaro.moreno@example.com", "00000010J", 7.4));
        alumnos.add(new Alumno("Emma", "Jiménez", "emma.jimenez@example.com", "00000011K", 9.7));
        alumnos.add(new Alumno("Adrián", "Muñoz", "adrian.munoz@example.com", "00000012L", 4.8));
        alumnos.add(new Alumno("Carla", "Álvarez", "carla.alvarez@example.com", "00000013M", 6.9));
        alumnos.add(new Alumno("Diego", "Romero", "diego.romero@example.com", "00000014N", 5.5));
        alumnos.add(new Alumno("Julia", "Alonso", "julia.alonso@example.com", "00000015O", 8.1));
        alumnos.add(new Alumno("Mario", "Gutiérrez", "mario.gutierrez@example.com", "00000016P", 2.9));
        alumnos.add(new Alumno("Alba", "Navarro", "alba.navarro@example.com", "00000017Q", 7.0));
        alumnos.add(new Alumno("Marcos", "Torres", "marcos.torres@example.com", "00000018R", 5.9));
        alumnos.add(new Alumno("Sara", "Domínguez", "sara.dominguez@example.com", "00000019S", 10.0));
        alumnos.add(new Alumno("Javier", "Vázquez", "javier.vazquez@example.com", "00000020T", 4.1));
    }

    public void mostrarAlumnos(){
        // recorro . muestro datos
        /*for ( Alumno item: alumnos ) {
            item.mostrarDatos();
        }*/

        // alumnos.forEach(item -> item.mostrarDatos() );
        alumnos.forEach(Alumno::mostrarDatos);
    }
    public void buscarAlumno(String  dni){
        // foreach - if
        /*for ( Alumno item: alumnos)  {
            if(item.getDni().equalsIgnoreCase(dni)){
                System.out.println("Encontrado");
                return;
            }
        }
        System.out.println("No encontrado");*/
        // dame una copia y evalua de uno en uno, quien cumple condicion (si es true) -> a la lista
        Optional<Alumno> buscado = alumnos.stream().filter(item-> item.getDni().equalsIgnoreCase(dni)).findFirst();
        System.out.println(buscado.isPresent() ? buscado.get().getNombre(): "no esta en la lista");
    }

    public void mediaNotas(){
        // variable - recorro sumatorio - divido
        /*double media = 0;
        for (Alumno item: alumnos) {
            media +=item.getNota();
        }
        // media/alumnos.size();

         */
        // alumnos, copia, de uno en uno lo pasas a nota
        // [A1,A2,A3,A4]
        // [N1,N2,N3,N4]
        System.out.println("MAX "+alumnos.stream().mapToDouble(Alumno::getNota).max().orElse(0));
        System.out.println("MIN "+alumnos.stream().mapToDouble(Alumno::getNota).min().orElse(0));
        System.out.println(alumnos.stream().mapToDouble(Alumno::getNota).average().orElse(0));
    }

    public void obtenerMejor(){
        alumnos.stream().sorted(Comparator.comparingDouble(Alumno::getNota)).toList().get(alumnos.size()-1).mostrarDatos();
    }

}

// TODO -  ejercicios lamda(notion) test (plataforma)


/*
    public void nombre( param) { cuerpo }
    nombre();

    (p) -> body // solo con una linea. Esta linea es el return implicito
    (p) -> {body con mas de una linea}

 */
