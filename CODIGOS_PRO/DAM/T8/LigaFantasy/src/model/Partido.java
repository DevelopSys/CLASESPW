package model;

public class Partido {

    private Equipo equipoLocal, equipoVisitante;
    private int golesLocal, golesVisitante;
    private String fecha;

    public Partido(){}
    public Partido(Equipo equipoLocal, Equipo equipoVisitante){
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
    }

    public void disputar(){
        // TODO
        // cada vez que se juega un partido
        // random (0-3) -> a cada equipo
        // eL: 3 eV: 2 -> eL + 3puntos
        // eL: 2 eV: 3 -> eV + 3puntos
        // eL: 2 eV: 2 -> eV / eL + 1puntos

    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(Equipo equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public int getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(int golesLocal) {
        this.golesLocal = golesLocal;
    }

    public int getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(int golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
