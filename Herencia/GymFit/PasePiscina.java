package Herencia.GymFit;

public class PasePiscina extends Suscripcion{
    private boolean accesoSauna;

    public PasePiscina(String nombreCliente, double PrecioMensual, boolean accesoSauna){
        super(nombreCliente, PrecioMensual);
        this.accesoSauna = accesoSauna;
    }

    public boolean getAccesoSauna(){
        return accesoSauna;
    }

    @Override
    public String tipo() {
        return "Piscina";
    }

    @Override
    public String toString() {
        return tipo() + ", " + super.toString() + ", Acceso a sauna: " +  accesoSauna ;
    }
}
