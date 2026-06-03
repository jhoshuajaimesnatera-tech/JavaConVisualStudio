package Herencia.ClashArena;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Torneo miTorneo = new Torneo("Max Trofeos");

        System.out.println("===INSCRIPCION DE JUGADOR");
        try {
            System.out.println("Introduce el nombre del jugador: ");
            String nick = sc.nextLine();

            System.out.println("Introduce el numero de copas: ");
            int numCopas = sc.nextInt();

            Jugador j = new Jugador(nick, numCopas);
            miTorneo.agregarJugador(j); 
            
        } catch (InputMismatchException e){
            System.out.println("ERROR, debes introducir un numero entero");
        }
      
        miTorneo.mostrarListaJugadores();
        sc.close();
    }
}
