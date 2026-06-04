package Herencia.RentCarPucela;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class GestionFlota {
    private ArrayList<Vehiculo> ListaVehiculos;

    public GestionFlota(){
        this.ListaVehiculos = new ArrayList<>();
    }

    public void registrarVehiculo(Vehiculo v){
        ListaVehiculos.add(v);
        System.out.println("Se agrego el vehiculo con exito");
    }

    public Vehiculo buscarVehiculo(String matricula){
      for (Vehiculo v : ListaVehiculos) {
         if(v.getMatricula().equals(matricula)){
            return v;
        }
      }
      return null;
    }

    public double calcularIngresosTotales(int dias){
        double totalAcumulado = 0;

        for (Vehiculo v : ListaVehiculos) {
            totalAcumulado += v.calcularPrecioAlquiler(dias);
            
            if(v instanceof Coche){
                totalAcumulado += 10.00;
            }
        }
       return totalAcumulado;
    }

    public void exportarFlota(){
        String ruta = "informe_flota.txt";

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
            if(ListaVehiculos.isEmpty()){
                System.out.println("La lista esta vacia");
                return;
            }
            
            for (Vehiculo v : ListaVehiculos) {
               bw.write(v.toString());   
               bw.newLine();  
            }
        
            System.out.println("Exportacion realizada con exito");
            
        } catch (IOException e) {
            System.out.println("Error de escritura: " + e.getMessage());
        }
    }
}
