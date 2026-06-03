package Herencia.ApexRacing;

public abstract class  VehiculoCarrera {
    protected String nombre;
    protected int velocidadBase;
    protected Boolean patrocinado;

    public VehiculoCarrera(String nombre, int velocidadBase, boolean patrocinado){
        this.nombre = nombre;
        this.patrocinado = patrocinado;
        if(this.velocidadBase < 100){
            this.velocidadBase = 100;
        }else{
            this.velocidadBase = velocidadBase;
        }
    }

    public String toString(){
        return "Nombre: " + this.nombre + ", Velocidad base: "  + this.velocidadBase + ", Patrocinado: " + this.patrocinado;
    }

    public abstract int calcularVelocidadMaxima(); 
}


