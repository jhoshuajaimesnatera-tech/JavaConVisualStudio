package Herencia.ApexRacing;

public class MotoGP extends VehiculoCarrera {
    protected boolean turbo;

    public MotoGP (String nombre, int velocidadBase, boolean patrocinado, boolean turbo){
        super(nombre, velocidadBase, patrocinado);
        this.turbo = turbo;
    }

    @Override
    public int calcularVelocidadMaxima() {
       if (turbo) {
            return velocidadBase + 50;
       }else{
        return velocidadBase;
       }
    }

    @Override
    public String toString() {
        return super.toString() + ", Turbo: " + this.turbo + ", Velocidad maxima: " + calcularVelocidadMaxima();
    }
}
