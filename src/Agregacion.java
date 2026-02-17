/*
En la agregación, un objeto utiliza a otro, pero ambos pueden existir de forma independiente. Por ejemplo, un Alumno puede tener varias Asignaturas, pero si el alumno deja de existir en el sistema, las asignaturas siguen existiendo.
*/

class Asignatura {
    String nombre;

    public Asignatura(String nombre) {
        this.nombre = nombre;
    }
}

class AlumnoAg {
    private final Asignatura asignatura;

    public AlumnoAg(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

    public void mostrar() {
        System.out.println("Asignatura: " + asignatura.nombre);
    }
}

public class Agregacion {
    public static void main(String[] _args) {
        Asignatura a = new Asignatura("Matemáticas");
        AlumnoAg al = new AlumnoAg(a);
        al.mostrar();
    }
}
