package Herencia.OtakuConer;

public abstract class  Producto {
    private String titulo;
    private double precio;

    public Producto(String titulo, double precio){
        this.titulo = titulo;
        if (precio <= 0) {
            this.precio = 5.00;
        }else{
              this.precio = precio;
        }
    }

    public String getTitulo(){
        return titulo;
    }

    public double getPrecio(){
        return precio;
    }
    
    public String toString(){
        return "Titulo: " + titulo + ", Precio: " + precio;
    }

    public abstract String tipo();

}
