/*
La composición es una relación entre clases en la que un objeto está formado por otros objetos que dependen totalmente de él para existir. Esto significa que, si el objeto principal se elimina, los objetos que lo componen también desaparecen, porque no pueden existir por sí solos. Por ejemplo, en una relación entre una Clase y sus Alumnos, si se elimina la clase dentro de un sistema, los alumnos asociados a esa clase también dejan de existir en ese contexto.
*/

class Alumno {
    String nombre;

    public Alumno(String nombre) {
        this.nombre = nombre;
    }
}

class Clase {
    private Alumno alumno; // composición

    public Clase(String nombreAlumno) {
        alumno = new Alumno(nombreAlumno);
    }

    public void mostrar() {
        System.out.println("Alumno: " + alumno.nombre);
    }
}

public class Composicion {
    public static void main(String[] args) {
        Clase c = new Clase("Carlos");
        c.mostrar();
    }
}
