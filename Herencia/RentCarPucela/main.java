package Herencia.RentCarPucela;

public class main {
    public static void main(String[] args) {
 
        GestionFlota rentCar = new GestionFlota();

        Coche coche1 = new Coche("1234-FCD", 50.0, false); 
        
        Moto moto1 = new Moto("5678-MKX", 30.0, 250);

        System.out.println("=== 1. REGISTRANDO VEHÍCULOS ===");
        rentCar.registrarVehiculo(coche1);
        rentCar.registrarVehiculo(moto1);

        System.out.println("\n=== 2. PROBANDO BUSCADOR POR MATRÍCULA ===");
        String matriculaExistente = "1234-FCD";
        String matriculaFalsa = "9999-ZZZ";

        Vehiculo v1 = rentCar.buscarVehiculo(matriculaExistente);
        if (v1 != null) {
            System.out.println("Encontrado: " + v1.toString());
        } else {
            System.out.println("No se encontro la matricula: " + matriculaExistente);
        }

        Vehiculo v2 = rentCar.buscarVehiculo(matriculaFalsa);
        if (v2 != null) {
            System.out.println("Encontrado: " + v2.toString());
        } else {
            System.out.println("Resultado correcto: El vehiculo " + matriculaFalsa + " no existe en el sistema.");
        }

        System.out.println("\n=== 3. CALCULANDO INGRESOS TOTALES ===");
        int diasSimulacion = 5;
        double ingresos = rentCar.calcularIngresosTotales(diasSimulacion);
        
        System.out.println("Ingresos estimados para toda la flota en " + diasSimulacion + " dias: " + ingresos + " EUR");

        System.out.println("\n=== 4. EXPORTANDO DATOS A DISCO ===");
        rentCar.exportarFlota();
    }
}