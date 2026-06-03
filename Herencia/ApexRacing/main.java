package Herencia.ApexRacing;

public class main {
    public static void main(String[] args) {
        Escudera miEscideria = new Escudera("Apex Racing DAM");
        Monoplaza miMonoplaza = new Monoplaza("El rojo", 120, true, 1.5);
        MotoGP miGp = new MotoGP("Rayo", 150, true, true);

        System.out.println("Añadir vehiculo");
        miEscideria.agregarVehiculo(miMonoplaza);
        miEscideria.agregarVehiculo(miGp);

        System.out.println("Velocidad promedio:");
        double promedio= miEscideria.calcularVelocidadPrmedio();
        System.out.println("Velocidad prmedio: " + promedio + "Km/h" );
       
      System.out.println("Lista de vehiculos");
      miEscideria.mostrarLista();
    }
}
