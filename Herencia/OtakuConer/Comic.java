package Herencia.OtakuConer;

public class Comic extends Producto{
    private String editorial;

    public Comic(String titulo, double precio, String editorial){
        super(titulo, precio);
        this.editorial = editorial;
    }

    public String getEditorial(){
        return editorial;
    }

    @Override
    public String tipo() {
        return "Comic";
    }

    @Override
    public String toString() {
        return tipo() + ", " + super.toString() + ", Editorial: " + getEditorial();
    }

}
