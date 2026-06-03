package Herencia.TechInnovate;

public class Gerente extends Empleado{
    private double departamentoBonus;

    public Gerente(String nombre, double salarioBase, int aniosAntiguedad, double departamentoBonus){
        super(nombre, salarioBase, aniosAntiguedad);
        this.departamentoBonus = departamentoBonus;
    }

    @Override
    public double calcularSalarioTotal() {
        return getSalarioBase() + departamentoBonus;
    }

    public double getDepartamentoBonus(){
        return departamentoBonus;
    }

    @Override
    public String toString() {
        return "Gerente: " + super.toString() + ", Salario total: " + calcularSalarioTotal();
    }
}
