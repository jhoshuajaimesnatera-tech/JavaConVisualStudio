package Herencia.RentCarPucela;

public class Moto extends Vehiculo{
    private int cilindrada;

    public Moto(String matricula, double precioBaseDia, int cilindrada){
        super(matricula, precioBaseDia);
        this.cilindrada = cilindrada;
    }

    public int cilindrada(){
        return cilindrada;
    }

    @Override
    public String obtenerTipo() {
        return "Moto";
    }

    @Override
    public double calcularPrecioAlquiler(int Dia) {
       if(cilindrada > 125){
             return (getPrecioBaseDia() * Dia) + (Dia * 5);
       }else{
         return getPrecioBaseDia() * Dia;
       }
       
    }

    @Override
    public String toString() {
        return obtenerTipo() + ", " + super.toString() + ", Precio total: " + calcularPrecioAlquiler(0);
    }
}
