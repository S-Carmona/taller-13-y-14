// Clase Utilidades con métodos sobrecargados
class Utilidades {

    // 1. Sumar dos números enteros
    public int sumar(int a, int b) {
        return a + b;
    }

    // 2. Sumar dos números decimales
    public double sumar(double a, double b) {
        return a + b;
    }

    // 3. Sumar tres números enteros
    public int sumar(int a, int b, int c) {
        return a + b + c;
    }
}

// Clase de prueba
public class MainPolimorfismoEstatico {
    public static void main(String[] args) {
        Utilidades calc = new Utilidades();

        // Validación del correcto funcionamiento por consola
        System.out.println("Suma de dos enteros: " + calc.sumar(5, 10));
        System.out.println("Suma de dos decimales: " + calc.sumar(4.5, 3.2));
        System.out.println("Suma de tres enteros: " + calc.sumar(10, 20, 30));
    }
}
