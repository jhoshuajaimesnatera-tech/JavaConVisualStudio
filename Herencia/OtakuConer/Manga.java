package Herencia.OtakuConer;

public class Manga extends Producto{
    private boolean tomoUnico;

    public Manga (String titulo, double precio, boolean tomoUnico){
        super(titulo, precio);
        this.tomoUnico = tomoUnico;
    }

    public boolean getTomoUnico(){
        return tomoUnico;
    }

   @Override
   public String tipo() {
       return "Manga";
   }

   @Override
   public String toString() {
       return tipo()+ ", " + super.toString() + ", ¿Tomo unico?: " + getTomoUnico();
   }
}
