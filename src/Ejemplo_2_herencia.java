class Animal {
    public String tipo;
    protected int peso;
    private String color;

    public Animal(String tipo, int peso, String color) {
        this.tipo = tipo;
        this.peso = peso;
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

class Perro extends Animal {
    private String raza;

    public Perro(String tipo, int peso, String color, String raza) {
        super(tipo, peso, color);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
}

public class Ejemplo_2_herencia {
    public static void main(String[] args) {
        Perro p = new Perro("Mamífero", 25, "Café", "Labrador");

        System.out.println("Tipo: " + p.tipo);
        System.out.println("Peso: " + p.peso);
        System.out.println("Color: " + p.getColor());
        System.out.println("Raza: " + p.getRaza());
    }
}
