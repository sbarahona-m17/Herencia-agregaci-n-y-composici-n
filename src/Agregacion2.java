// Ejemplo de agregación: una Biblioteca tiene un Libro

class Libro {
    String titulo;

    public Libro(String titulo) {
        this.titulo = titulo;
    }
}

class Biblioteca {
    private final Libro libro;

    public Biblioteca(Libro libro) {
        this.libro = libro;
    }

    public void mostrar() {
        System.out.println("Libro: " + libro.titulo);
    }
}

public class Agregacion2 {
    public static void main(String[] args) {
        Libro l = new Libro("Don Quijote");
        Biblioteca b = new Biblioteca(l);
        b.mostrar();
    }

}