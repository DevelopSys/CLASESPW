import controller.Liga;
import model.Equipo;
import model.Jugador;
import model.Partido;
import util.Posicion;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        int id = 0;
        ArrayList<Jugador> lista = new ArrayList<>();




        final String[] posiciones = new String[]{"POR", "DEF", "MED", "DEL"};
        Liga liga = new Liga("BBVA");


        liga.inscribirEquipo(new Equipo("Real Madrid",900000));
        liga.inscribirEquipo(new Equipo("Barsa",900000));
        liga.inscribirEquipo(new Equipo("Atleti",900000));
        liga.inscribirEquipo(new Equipo("Sevilla",900000));
        liga.inscribirEquipo(new Equipo("Valencia",900000));
        liga.inscribirEquipo(new Equipo("Betis",900000));
        liga.inscribirEquipo(new Equipo("Depor",900000));
        liga.inscribirEquipo(new Equipo("Real Sociedad",900000));
        liga.inscribirEquipo(new Equipo("Elche",900000));
        liga.registrarJugadorMercado(new Jugador(2, "Pedri", 95, 200000, Posicion.MED));
        liga.registrarJugadorMercado(new Jugador(3, "Alvaro", 50000, Posicion.DEF));
        liga.registrarJugadorMercado(new Jugador(1, "Vinicius", 89, 100000, Posicion.DEL));
        liga.registrarJugadorMercado(new Jugador(4, "Lamine", 91,350000, Posicion.DEL));
        liga.registrarJugadorMercado(new Jugador(5, "Rodi", 95,450000, Posicion.MED));
        liga.ficharJugador("Barsa",5);
        liga.ficharJugador("Barsa",4);
        liga.ficharJugador("Real Madrid",1);
        liga.ficharJugador("Real Madrid",3);
        liga.comenzarCompeticion();
        liga.mostrarEquipos();
        // liga.mostrarMercado();
        // liga.mostrarEquipos();
        /*
        Partido partido = new Partido(madrid,barsa);
        partido.disputar();

        madrid.ficharJugador(vinicius);
        madrid.ficharJugador(pedri);
        madrid.ficharJugador(lamine);
        // madrid.ficherJugador(arbeloa);
        madrid.mostrarDatos();
        madrid.venderJugador(4);
        madrid.mostrarDatos();
        madrid.mostrarJugadores();
        // madrid.mostrarJugadores();
        // madrid.mostrarJugadoresEstrella();
        // pedri.mostrarDatos();
        // madrid.mostrarDatos();
        /*for (int i = 0; i < 4; i++) {
            lista.add(vinicius);
        }
        System.out.println("lista = " + lista);*/


    }
}
