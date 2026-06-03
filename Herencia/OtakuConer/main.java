package Herencia.OtakuConer;

public class main {
    public static void main(String[] args) {
        Inventario tienda = new Inventario();

        Producto manga1 = new Manga("Chainsaw man", 8.00, false);
        Producto comic1 = new Comic("Spider-Man: Blue", 22.5, "Panini Comics");

        tienda.agregarProducto(manga1);
        tienda.agregarProducto(comic1);

        System.out.println("===Guerdado de inventario en el disco duro===");
        tienda.guardadoFichero();
    }
}
