package model;

public class Partido {

    private Equipo local, visitante;
    private int gLocal, gVisitante;

    public Partido() {
    }

    public Partido(Equipo local, Equipo visitante) {
        this.local = local;
        this.visitante = visitante;
    }

    public void jugar(){
        gLocal = (int) (Math.random()*4); // 0-3
        gVisitante = (int) (Math.random()*4); // 0-3

        if (gLocal > gVisitante){
            local.setPuntos(local.getPuntos()+3);
        } else if(gLocal<gVisitante){
            visitante.setPuntos(visitante.getPuntos()+3);
        } else {
            local.setPuntos(local.getPuntos()+1);
            visitante.setPuntos(visitante.getPuntos()+1);
        }
    }

    public Equipo getLocal() {
        return local;
    }

    public void setLocal(Equipo local) {
        this.local = local;
    }

    public Equipo getVisitante() {
        return visitante;
    }

    public void setVisitante(Equipo visitante) {
        this.visitante = visitante;
    }

    public int getgLocal() {
        return gLocal;
    }

    public void setgLocal(int gLocal) {
        this.gLocal = gLocal;
    }

    public int getgVisitante() {
        return gVisitante;
    }

    public void setgVisitante(int gVisitante) {
        this.gVisitante = gVisitante;
    }
}
