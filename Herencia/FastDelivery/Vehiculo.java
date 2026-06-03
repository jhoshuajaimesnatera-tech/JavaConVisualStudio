package Herencia.FastDelivery;

public abstract class Vehiculo {
    private String matricula;
    private double cargaMax;

    public Vehiculo(String matricula, double cargaMax){
        this.matricula = matricula;

        if(cargaMax <=0){
            this.cargaMax = 100.00;
        }else{
            this.cargaMax = cargaMax;
        }
    }

    public String getMatricula(){
        return matricula;
    }

    public double getCargaMax(){
        return cargaMax;
    }

    public String toString(){
        return "Matricula: " + matricula + ", Carga maxima: " + cargaMax + "Kg";
    }

    public abstract String tipo();
}
