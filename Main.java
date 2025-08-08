// Clase principal
// Clase principal
public class Main {
    public static void main(String[] args) {
        // Creamos objetos de las clases hijas
        Vehiculo miAuto = new Auto("Toyota", "Corolla");
        Vehiculo miMoto = new Motocicleta("Yamaha", "R15");

        // Polimorfismo: llama al método encender() adecuado
        miAuto.encender();
        miMoto.encender();
    }
}
