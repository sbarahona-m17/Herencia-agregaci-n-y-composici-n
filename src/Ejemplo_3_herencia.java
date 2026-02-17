class Vehiculo {
    public String marca;
    protected int velocidad;
    private int año;

    public Vehiculo(String marca, int velocidad, int año) {
        this.marca = marca;
        this.velocidad = velocidad;
        this.año = año;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }
}

class Carro extends Vehiculo {
    private int puertas;

    public Carro(String marca, int velocidad, int año, int puertas) {
        super(marca, velocidad, año);
        this.puertas = puertas;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }
}

public class Ejemplo_3_herencia {
    public static void main(String[] args) {
        Carro c = new Carro("Toyota", 180, 2022, 4);

        System.out.println("Marca: " + c.marca);
        System.out.println("Velocidad: " + c.velocidad);
        System.out.println("Año: " + c.getAño());
        System.out.println("Puertas: " + c.getPuertas());
    }
}
