package Herencia.TechInnovate;

public class Desarrollador extends Empleado {
    private String lenguajePrincipal;

    public Desarrollador(String nombre, double salarioBase, int aniosAntiguedad, String lenguajePrincipal){
        super(nombre, salarioBase, aniosAntiguedad);
        this.lenguajePrincipal = lenguajePrincipal;
    }

   @Override
   public double calcularSalarioTotal() {
       return getSalarioBase() + getAnioAntiguedad() * 100.00;
   }

   public String getLenguajePrincipal(){
    return lenguajePrincipal;
   }

   @Override
   public String toString() {
       return  "Desarrollador: " + super.toString() + ", Salario total: " + calcularSalarioTotal();
   }
}
