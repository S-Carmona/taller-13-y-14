// Clase abstracta base
abstract class Figura {

    // Método abstracto que las subclases están obligadas a implementar
    public abstract double calcularArea();
}

// Clase derivada Rectangulo
class Rectangulo extends Figura {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    // Implementación obligatoria de calcularArea
    @Override
    public double calcularArea() {
        return ancho * alto;
    }
}

// Clase derivada Triangulo
class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // Implementación obligatoria de calcularArea
    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}

// Clase de prueba
public class MainFigurasAbstractas {
    public static void main(String[] args) {
        // Instanciar objetos de las clases concretas
        Figura rec = new Rectangulo(5.0, 4.0);
        Figura tri = new Triangulo(6.0, 3.0);

        // Mostrar las áreas calculadas
        System.out.println("Área del Rectángulo: " + rec.calcularArea());
        System.out.println("Área del Triángulo: " + tri.calcularArea());
    }
}