package Herencia.ClashArena;

import java.util.ArrayList;

public class Torneo {
    private String nombreTorneo;
    private ArrayList<Jugador> listaInscritos;

    public Torneo(String nombreTorneo){
        this.nombreTorneo = nombreTorneo;
        this.listaInscritos = new ArrayList<>();
    }

    public String getNombreTorneo() {
        return nombreTorneo;
    }

    public void agregarJugador(Jugador j){
        listaInscritos.add(j);
        System.out.println("Jugador añadido");
    }

    public void mostrarListaJugadores(){
        System.out.println("=== Lista de jugadores del torneo: " + nombreTorneo);
        if (listaInscritos.isEmpty()) {
            System.out.println("No se han inscrito jugadores");
        }else{
            for (Jugador j : listaInscritos) {
                System.out.println(j);
            }
        }
    }
}
