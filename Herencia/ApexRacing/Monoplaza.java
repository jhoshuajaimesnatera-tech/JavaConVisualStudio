package Herencia.ApexRacing;

public class Monoplaza extends VehiculoCarrera {
    protected double cargaAerodinamica;

    public  Monoplaza (String nombre, int velocidadBase, boolean patrocinado ,double cargaAerodinamica) {
        super(nombre, velocidadBase, false);
        this.cargaAerodinamica= cargaAerodinamica;
    }

    @Override
    public int calcularVelocidadMaxima() {
        return (int) (velocidadBase * cargaAerodinamica);
    }

    @Override
    public String toString() {
        return super.toString() + ", Carga aerodinamica: "+ this.cargaAerodinamica + ", Velocidad maxima: " + calcularVelocidadMaxima();
    }
}
