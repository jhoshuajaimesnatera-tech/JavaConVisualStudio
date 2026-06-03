package Herencia.TechInnovate;

public class main {
    public static void main(String[] args) {
        Empresa miEmpresa = new Empresa("TechInnovate");

        Desarrollador d1 = new Desarrollador("Juan", 1000.00, 3, "Java");

        Gerente g1 = new Gerente("Ana", 2500.00, 3, 400.00);
        
        System.out.println("Contratacion personal");
        miEmpresa.contratar(d1);
        miEmpresa.contratar(g1);

        System.out.println("Plantilla");
        miEmpresa.mostrarPlantilla();

        System.out.println("Costo de los salarios de la empresa: ");
        double costeTotal = miEmpresa.calcularCostoTotalSalarios();
        System.out.println(costeTotal);
    }
}
