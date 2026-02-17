class Persona {
    public String nombre;
    protected int edad;
    private String documento;

    // Constructor
    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    // Getter y Setter
    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}

class Estudiante extends Persona {
    private String carrera;

    public Estudiante(String nombre, int edad, String documento, String carrera) {
        super(nombre, edad, documento);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
}

public class Ejemplo_1_herencia {
    public static void main(String[] args) {
        Estudiante e = new Estudiante("Ana", 18, "12345", "Ingeniería");

        System.out.println("Nombre: " + e.nombre);
        System.out.println("Edad: " + e.edad);
        System.out.println("Documento: " + e.getDocumento());
        System.out.println("Carrera: " + e.getCarrera());
    }
}
