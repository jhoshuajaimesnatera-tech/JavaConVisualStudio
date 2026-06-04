package Herencia.RentCarPucela;

public class Coche extends Vehiculo{
    private boolean esHibrido;

    public Coche(String matricula, double precioBaseDia, boolean esHibrido){
        super(matricula, precioBaseDia);
        this.esHibrido = esHibrido;
    }

    public boolean esHibrido(){
        return esHibrido;
    }

    @Override
    public String obtenerTipo() {
        return "Coche";
    }

    @Override
    public double calcularPrecioAlquiler(int Dia) {
       if (!esHibrido) {
            return (getPrecioBaseDia() * Dia) + 30;
       }else{
                return getPrecioBaseDia() * Dia;
       }
    }

    
    @Override
    public String toString() {
        return obtenerTipo() + ", " + super.toString() + ", Precio total: " + calcularPrecioAlquiler(0);
    }
}
