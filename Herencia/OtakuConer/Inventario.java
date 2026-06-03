package Herencia.OtakuConer;

import java.util.ArrayList;
import java.io.FileReader; // para conectar el archivo fisico en el disco
import java.io.FileWriter;
import java.io.BufferedWriter; // para tener memoria intermedia que hace la escritura eficiente
import java.io.IOException; // la excepcion de entrada/salida

public class Inventario {
    private ArrayList<Producto> listaProductos;

    public Inventario(){
        this.listaProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto p){
        listaProductos.add(p);
        System.out.println("Producto agregado con exito");
    }

    public void guardadoFichero(){
        String ruta = "Inventario_otakiConer.txt";

        // esta linea de codigo lo que hace es abrir y cerrar el fichero pase lo que pase 
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {

            if(listaProductos.isEmpty()){
                System.out.println("El inventario esta vacio");
                return;
            }

            // Con esto recorreremos la lista 
            for (Producto p : listaProductos) {
                bw.write(p.toString()); // Con esto usamos el toString que creamos
                bw.newLine(); // salto de linea
            }

            System.out.println("Inventario volcado con exito  en: " + ruta);
            
        } catch (IOException e) {
            // Captura obligatoria por si falla el disco o los permisos
           System.out.println("ERROR al escribir en el archivo: " + e.getMessage());
        }
    }

}
