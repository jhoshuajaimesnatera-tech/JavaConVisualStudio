package Herencia.GymFit;

public class main {
    public static void main(String[] args) {
        GestionSuscripciones gimnasio = new GestionSuscripciones();

        // Creamos pases usando polimorfismo
        Suscripcion cliente1 = new PaseMusculacion("Carlos Gomez", 45.0, 4); // 4 horas de entrenador
        Suscripcion cliente2 = new PasePiscina("Ana Lopez", 35.5, true);      // Con acceso a sauna

        // Los damos de alta en el sistema
        gimnasio.darDeAlta(cliente1);
        gimnasio.darDeAlta(cliente2);

        // Volcamos los pases al fichero de texto
        System.out.println("\n=== Guardando pases en el registro ===");
        gimnasio.guardarPasesTexto();
    }
}