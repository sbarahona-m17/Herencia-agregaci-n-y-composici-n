// Ejemplo de composición: una Casa tiene una Habitacion

class Habitacion {
    String tipo;

    public Habitacion(String tipo) {
        this.tipo = tipo;
    }
}

class Casa {
    private final Habitacion habitacion; // puede marcarse como final si no se reasigna

    public Casa() {
        habitacion = new Habitacion("Dormitorio");
    }

    public void mostrar() {
        System.out.println("Habitación: " + habitacion.tipo);
    }
}

public class Composicion2 {
    public static void main(String[] args) {
        Casa casa = new Casa();
        casa.mostrar();
    }

}