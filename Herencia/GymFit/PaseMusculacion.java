package Herencia.GymFit;

public class PaseMusculacion extends Suscripcion{
    private int horasEntrenador;

    public PaseMusculacion(String nombre, double PrecioMensual, int horasEntrenador){
        super(nombre, PrecioMensual);
        this.horasEntrenador = horasEntrenador;
    }

    public int getHorasEntrenador(){
        return horasEntrenador;
    }

    @Override
    public String tipo() {
        return "Musculacion";
    }

    @Override
    public String toString() {
        return tipo() + ", " + super.toString() + ", Acceso a " + ", Horas mensuales: " + horasEntrenador;
    }
}
