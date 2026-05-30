// Clase base
class Animal {
    // Método general a ser sobrescrito
    public void hacerSonido() {
        System.out.println("El animal hace un sonido general.");
    }
}

// Clase derivada Perro
class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra: ¡Guau, guau!");
    }
}

// Clase derivada Gato
class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El gato maúlla: ¡Miau, miau!");
    }
}

// Clase de prueba
public class MainPolimorfismoDinamico {
    public static void main(String[] args) {
        // Uso de referencias de la clase base para apuntar a objetos derivados
        Animal miPerro = new Perro();
        Animal miGato = new Gato();

        System.out.println("--- Probando Sonidos de Animales ---");
        miPerro.hacerSonido(); // Llama a la versión de Perro en tiempo de ejecución
        miGato.hacerSonido();  // Llama a la versión de Gato en tiempo de ejecución
    }
}
