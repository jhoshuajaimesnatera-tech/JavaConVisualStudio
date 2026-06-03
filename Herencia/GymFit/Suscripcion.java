package Herencia.GymFit;

public abstract class Suscripcion {
    private String nombreCliente;
    private double PrecioMensual;

    public Suscripcion(String nombreCliente, double PrecioMensual){
        this.nombreCliente = nombreCliente;
        if (PrecioMensual <= 0) {
            this.PrecioMensual =29.99;
        }else{
            this.PrecioMensual = PrecioMensual;
        }
    }
    
    public String getNombreCliente(){
        return nombreCliente;
    }

    public double getPrecioMensua(){
        return PrecioMensual;
    }

    public String toString(){
        return "Cliente: " + nombreCliente + ", Pago: " + PrecioMensual + "€";
    }

    public abstract String tipo();

}
