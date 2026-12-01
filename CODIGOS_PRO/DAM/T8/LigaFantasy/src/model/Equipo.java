package model;

import java.util.ArrayList;
import java.util.function.Predicate;

public class Equipo {

    private String nombre;
    private int presupuesto, calidad, puntos;
    private ArrayList<Jugador> plantilla;

    public Equipo() {
    }

    public Equipo(String nombre, int presupuesto) {
        this.nombre = nombre;
        this.presupuesto = presupuesto > 2000000 ? 1000000 : presupuesto;
        // this.punto = 0
        // this.calidad = 0
        this.plantilla = new ArrayList<>(); // size 0
    }

    public Equipo(String nombre, int presupuesto, ArrayList<Jugador> plantilla) {
        this.nombre = nombre;
        this.presupuesto = presupuesto > 100000000 ? 1000000 : presupuesto;
        // this.punto = 0
        this.plantilla = plantilla; // size ?
        for (Jugador item : plantilla) {
            calidad += item.getCalidad();
        }
        calidad /= plantilla.size();
    }

    public Jugador venderJugador(int id) {

        Jugador jugador = buscarJugador(id);
        /*for ( Jugador item : plantilla ) {
            if (item.getId() == id){
                presupuesto += item.getPrecio();
                plantilla.remove(item);
                System.out.println("Jugador vendido por "+item.getPrecio());
                return; // termina el metodo
            }
        }
        System.out.println("El jugador no esta en la plantilla");*/
        boolean borrado = plantilla.removeIf(new Predicate<Jugador>() {
            @Override
            public boolean test(Jugador jugador) {
                return jugador.getId() == id;
            }
        });
        /*
        if (borrado){
            System.out.println("BOrrado correctamente");
        } else {
            System.out.println("No esta en la plantilla");
        }
         */
        System.out.println(borrado ? "Borrado correctamente" : "No se encuentra");
        return jugador;

    }

    public boolean ficharJugador(Jugador jugador) {
        if (presupuesto > jugador.getPrecio() && plantilla.size() < 3) {
            this.presupuesto -= jugador.getPrecio();
            this.plantilla.add(jugador);
            System.out.println("Fichado!!");
            return true;
        }
        System.out.println("No tienes suficiente fichas / dinero");
        return false;


    }

    public void mostrarJugadoresEstrella() {
        for (Jugador item : plantilla) {
            if (item.isEstrella()) {
                item.mostrarDatos();
            }
        }
    }

    public void mostrarJugadores() {
        for (Jugador item : plantilla) {
            System.out.println("Mostrando datos de " + item.getNombre());
            item.mostrarDatos();
        }
    }

    private Jugador buscarJugador(int id) {
        for (Jugador item : plantilla) {
            if (item.getId() == id)
                return item;
        }
        return null;
    }


    public void mostrarDatos() {
        System.out.println("nombre = " + nombre + " presupuesto = " + presupuesto + " puntos = " + puntos);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(int presupuesto) {
        this.presupuesto = presupuesto;
    }

    public ArrayList<Jugador> getPlantilla() {
        return plantilla;
    }

    public void setPlantilla(ArrayList<Jugador> plantilla) {
        this.plantilla = plantilla;
    }

    public int getCalidad() {
        return calidad;
    }

    public void setCalidad(int calidad) {
        this.calidad = calidad;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }
}
