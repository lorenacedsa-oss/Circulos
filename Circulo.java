
import java.util.Scanner;

class Circulo {
    // Atributo estático y constante
    public static final double PI = 3.14;

    // Atributo de instancia
    private double radio;

    // Constructor
    public Circulo(double radio) {
        this.radio = radio;
    }

    // Constructor por defecto
    public Circulo() {
        this(0.0);
    }

    // Getters y setters
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    // Métodos para calcular área y circunferencia
    public double area() {
        return PI * radio * radio;
    }

    public double longitud() {
        return 2 * PI * radio;
    }
}


class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el radio del círculo: ");
        double r = sc.nextDouble();

        Circulo c = new Circulo();
        c.setRadio(r);

        System.out.println("Área: " + c.area());
        System.out.println("Longitud: " + c.longitud());

        sc.close();
    }
}