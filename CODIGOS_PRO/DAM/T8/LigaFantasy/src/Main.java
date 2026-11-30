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
        Jugador pedri = new Jugador(2, "Pedri", 95, 200000, Posicion.MED);
        Jugador arbeloa = new Jugador(3, "Alvaro", 50000, Posicion.DEF);
        Jugador vinicius = new Jugador(1, "Vinicius", 89, 100000, Posicion.DEL);
        Jugador lamine = new Jugador(4, "Lamine", 91,350000, Posicion.DEL);
        Equipo madrid = new Equipo("Real Madrid",900000);
        Equipo barsa = new Equipo("Real Madrid",900000);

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
        }*/
        System.out.println("lista = " + lista);


    }
}
