import model.Alumno;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {
        ArrayList<Alumno> alumnos = new ArrayList<>();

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

        // mostrar todos los alumnos??????
        /*for (Alumno item: alumnos) {
            item.mostrarDatos();
        }*/
        // funcion que itera los elementos de la coleccion
        // alumnos.forEach(item -> item.mostrarDatos() );
        // funcion que itera los elementos de la coleccion y llama a una referencia
        // alumnos.forEach(Alumno::mostrarDatos);
        // [A,A,A,A,A,A,A,A,A,A]
        // realiza una copia del array y analiza cada elemento individualmente
        /*for (Alumno item: alumnos) {
            if(item.getNota()>=5){
                // lo que quieras
            }
        }*/
        // alumnos.stream().filter(item-> item.getNota()>=5).forEach(Alumno::mostrarDatos);
        // suspensos.forEach(Alumno::mostrarDatos);
        // ArrayList<Alumno> aprobados = (ArrayList<Alumno>) alumnos.stream().filter(item-> item.getNota()>=5).toList();
        // nota media????? recorres, sumas y divides
        /*double media =0;
        for (Alumno item: alumnos) {
            media += item.getNota();
        }
        System.out.println("media = " + media/alumnos.size());

         */
        // System.out.println(alumnos.stream().mapToDouble(Alumno::getNota).average().getAsDouble());
        System.out.println(alumnos.stream().min(Comparator.comparingDouble(Alumno::getNota)).get().getNombre());
    }

    public void nombre(){  }
    /*
    (param) -> {body}
     */
}
