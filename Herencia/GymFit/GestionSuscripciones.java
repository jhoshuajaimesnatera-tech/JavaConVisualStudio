package Herencia.GymFit;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class GestionSuscripciones {
    private ArrayList<Suscripcion> ListaSuscripciones;

    public GestionSuscripciones (){
        this.ListaSuscripciones = new ArrayList<>();
    }

    public void darDeAlta(Suscripcion s){
        ListaSuscripciones.add(s);
        System.out.println("Dado de alta con exito");
    }

    public void guardarPasesTexto(){
       String ruta = "gimnasui_registro.txt";

        try (BufferedWriter bw = new BufferedWriter (new FileWriter(ruta, true))){
            if(ListaSuscripciones.isEmpty()){
                System.out.println("Lista vacia");
                return;
            }

            for (Suscripcion s : ListaSuscripciones) {
                bw.write(s.toString());
                bw.newLine();
            }

            System.out.println("Lista de suscripciones volcada con exito");
            
        } catch (IOException e) {
            System.out.println("ERROR AL ESCRIBIR " + e.getMessage());
        }
    }
}
