package Herencia.TechInnovate;

import java.util.ArrayList;

public class Empresa {
    private String nombreEmpresa;
    private ArrayList<Empleado> ListaEmpleados;

    public Empresa(String nombreEmpresa){
        this.nombreEmpresa = nombreEmpresa;
        this.ListaEmpleados = new ArrayList<>();
    }

    public String getNombreEmpresa(){
        return nombreEmpresa;
    }
    
    public void contratar(Empleado e){
        ListaEmpleados.add(e);
        System.out.println("Contratacion realizada con exito");
    }

    public double calcularCostoTotalSalarios(){
        if(ListaEmpleados.isEmpty()){
            return 0.00;
        }

        double CostoTotalSalarios = 0;

        for(Empleado e : ListaEmpleados){
            CostoTotalSalarios += e.calcularSalarioTotal();
        }
        return CostoTotalSalarios;
    }

    public void mostrarPlantilla(){
        System.out.println("=== Plantilla de la empresa " + getNombreEmpresa() + " ===");
        if(ListaEmpleados.isEmpty()){
            System.out.println("No tenemos empleados en plantilla");
        }else{
            for (Empleado e : ListaEmpleados) {
                System.out.println(e);
            }
        }
        System.out.println("==================================================");
    }
}
