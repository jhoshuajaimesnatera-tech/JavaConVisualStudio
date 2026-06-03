package Herencia.ApexRacing;

import java.util.ArrayList;
public class Escudera {
    protected String nombreEscuderia;
    protected ArrayList<VehiculoCarrera> ListaVeiculos; 

    public Escudera(String nombreEscuderia){
        this.nombreEscuderia = nombreEscuderia;
        this.ListaVeiculos = new ArrayList<>();
    }

    public void agregarVehiculo(VehiculoCarrera v){
        this.ListaVeiculos.add(v);
        System.out.println("El vehiculo se agrego exitosamen");
    }

    public double calcularVelocidadPrmedio () {
        if(ListaVeiculos.isEmpty()){
        return 0.0;
        }

        int sumaVelocidades = 0; // variable para guardar y delvolver la suma de las velocidades de la lista 

        // para recorrer la lista 
        for(VehiculoCarrera v : ListaVeiculos){
            sumaVelocidades += v.calcularVelocidadMaxima();
        }
        // hace el calculo de la suma de todas las velocidades entre el tamaño de la lista 
        return (double) sumaVelocidades / ListaVeiculos.size();
    }

    public void mostrarLista(){
        System.out.println("=== Lista de vehiculos: " + nombreEscuderia.toUpperCase() + " ===");
        for (VehiculoCarrera v : ListaVeiculos) {
            // con esto lo que haremos sera llamar al objeto y nos arrojara el toString
            System.out.println(v);
        }
    }
}
