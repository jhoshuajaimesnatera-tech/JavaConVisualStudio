package Herencia.RentCarPucela;

public abstract class Vehiculo {
    private String matricula;
    private double precioBaseDia;

    public Vehiculo( String matricula, double precioBaseDia){
        this.matricula = matricula;

        if(precioBaseDia <=0){
              this.precioBaseDia = 20.00;
        }else{
            this.precioBaseDia = precioBaseDia;
        }
    }

    public String getMatricula(){
        return matricula;
    }

    public double getPrecioBaseDia(){
        return precioBaseDia;
    }

    public String toString(){
        return "Matricula: " + matricula + ", Precio Base/Dia: " + precioBaseDia;
    }

    public abstract String obtenerTipo();
    public abstract double calcularPrecioAlquiler(int Dia);
}
