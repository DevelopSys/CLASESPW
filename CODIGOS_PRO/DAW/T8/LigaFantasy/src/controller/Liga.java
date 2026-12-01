package controller;

import model.Equipo;
import model.Jugador;
import model.Partido;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Predicate;

public class Liga {

    private String nombre;
    private ArrayList<Equipo> equipos;
    private ArrayList<Jugador> jugadores;
    private ArrayList<Partido> partidos;
    // TODO ArrayList<> partidos -> Partido(eq1, eq2, fecha, gLocal, gVisitante) -> jugarse y obtener un resultado (Random 0-3)
    /*
    Para obtener todos los partidos -> enfrento a todos los equipos de una liga en local y visitante
    Una vez tiene todos los partidos
     */

    public Liga() {
    }

    public Liga(String nombre) {
        this.nombre = nombre;
        this.equipos = new ArrayList<>();
        this.jugadores = new ArrayList<>();
        this.partidos = new ArrayList<>();
        // this.equipos = equipos;
        // equipos?
    }

    public void comenzarCompeticion(){
        /*
        1
        E1 - E2
        E1 - E3
        E1 - E4

        E2 - E3
        E2 - E4

        E3 - E4
         */
        // E1, E2, E3, E4 1ª vuelta
        for (int i = 0; i < equipos.size()-1 ; i++) {
            Equipo local = equipos.get(i);
            for (int j = i+1; j < equipos.size(); j++) {
                Equipo visitante = equipos.get(j);
                Partido partido = new Partido(local,visitante);
                partidos.add(partido);
            }
        }

        /*
        E4 - E3
        E4 - E2
        E4 - E1

        E3 - E2
        E3 - E1

        E2 - E1

         */
        // E1, E2, E3, E4 1ª vuelta
        for (int i = equipos.size()-1; i > 0 ; i--) {
            Equipo local = equipos.get(i);
            for (int j = i-1; j >= 0 ; j--) {
                Equipo visitante = equipos.get(j);
                Partido partido = new Partido(local,visitante);
                partidos.add(partido);
            }

        }

        for ( Partido item: partidos ) {
            item.jugar();
        }

    }
    public void incribirJugador(Jugador jugador){
        // pone el jugador en el mercado
        this.jugadores.add(jugador);
    }
    public void fichar(String nombreEquipo, int id){
        Equipo equipo = buscarEquipo(nombreEquipo);
        Jugador jugador = buscarJugador(id);
        if(equipo != null && jugador != null){
            if(equipo.ficharJugador(jugador)){
                jugadores.remove(jugador);
            }
        }
    }
    public void venta(String nombreEquipo, int id){
        Equipo equipo = buscarEquipo(nombreEquipo);

        if(equipo != null){
            Jugador jugadorVendido = equipo.venderJugador(id);
            if(jugadorVendido != null){
                jugadores.add(jugadorVendido);
            }
        }

    }
    // [equipos] = [equipo("madrid"), equipo("barsa"), equipo("atleti"), equipo("valencia) ]
    // equipo("barsa")
    public void inscribirEquipo(Equipo equipo) {
        // add
        // no quiero agregar un equipo si ya existe otro en la liga con ese nombre
        for (Equipo item : equipos) {
            if (item.getNombre().equalsIgnoreCase(equipo.getNombre())) {
                System.out.println("equipo duplicado");
                return; // termina el metodo
            }
        }
        this.equipos.add(equipo);
        System.out.println("Equipo agregado correctamente");
    }
    public void expulsarEquipo(String nombre) {
        // delete
        boolean respuesta = equipos.removeIf(new Predicate<Equipo>() {
            @Override
            public boolean test(Equipo equipo) {
                return equipo.getNombre().equalsIgnoreCase(nombre);
            }
        });

        System.out.println(respuesta ? "Borrado correctamente" : "No se encuentra el equipo");
    }
    private Jugador buscarJugador(int id){
        for (Jugador item: jugadores) {
            if(item.getId() == id){
                return item;
            }
        }
        return null;
    }

    public Equipo buscarEquipo(String nombre) {
        for (Equipo data : equipos) {
            if (data.getNombre().equalsIgnoreCase(nombre)) {
                data.mostrarDatos();
                return data;
            }
        }
        System.out.println("No se encuentra dicho equipo");
        return null;
    }

    public void mostrarJugadores(){
        for ( Jugador item: jugadores ) {
            item.mostrarDatos();
        }
    }

    public void mostrarEquipos() {

        equipos.sort(new Comparator<Equipo>() {
            @Override
            public int compare(Equipo o1, Equipo o2) {
                if (o1.getPuntos() > o2.getPuntos())
                    return -1;
                else if (o1.getPuntos() < o2.getPuntos())
                    return 1;
                return 0;
            }
        });
        for (Equipo item : equipos) {
            item.mostrarDatos();
        }
    }

    // [equipos] = [equipo("madrid",10), equipo("barsa",15), equipo("atleti",11), equipo("valencia",4) ]

    public void obtenerGanador() {

        equipos.sort(new Comparator<Equipo>() {
            @Override
            public int compare(Equipo o1, Equipo o2) {
                if (o1.getPuntos() > o2.getPuntos())
                    return -1;
                else if (o1.getPuntos() < o2.getPuntos())
                    return 1;
                return 0;
            }
        });
        System.out.println("El ganador es ");
        equipos.getFirst().mostrarDatos();
    }

    public void obtenerDescenso() {

        equipos.sort(new Comparator<Equipo>() {
            @Override
            public int compare(Equipo o1, Equipo o2) {
                if (o1.getPuntos() > o2.getPuntos())
                    return -1;
                else if (o1.getPuntos() < o2.getPuntos())
                    return 1;
                return 0;
            }
        });
        System.out.println("Descienden ");
        equipos.get(equipos.size()-2).mostrarDatos();
        equipos.getLast().mostrarDatos();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Equipo> getEquipos() {
        return equipos;
    }

    public void setEquipos(ArrayList<Equipo> equipos) {
        this.equipos = equipos;
    }
}
