package Herencia.TechInnovate;

public  abstract class Empleado {
    private String nombre;
    private double salarioBase;
    private int aniosAntiguedad;

    public Empleado(String nombre, double salarioBase, int aniosAntiguedad){
        this.nombre = nombre;
        this.aniosAntiguedad = aniosAntiguedad;
        if(salarioBase < 1200){
            this.salarioBase = 1200;
        }else{
             this.salarioBase = salarioBase;
        }
    }

    public String getNombre(){
        return nombre;
    }

    public double getSalarioBase(){
        return salarioBase;
    }

    public int getAnioAntiguedad(){
        return aniosAntiguedad;
    }

    public String toString(){
        return "Nombre: " + nombre + ", Salario base: " + salarioBase + ", Años de antiguedad: " + aniosAntiguedad;
    }

    public abstract double calcularSalarioTotal();
}

