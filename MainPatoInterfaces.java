// Interfaz 1
interface Volador {
    void volar();
}

// Interfaz 2
interface Nadador {
    void nadar();
}

// Clase Pato que implementa ambos contratos de comportamiento
class Pato implements Volador, Nadador {
    private String nombre;

    public Pato(String nombre) {
        this.nombre = nombre;
    }

    // Implementación del método de Volador
    @Override
    public void volar() {
        System.out.println(nombre + " está batiendo sus alas y volando.");
    }

    // Implementación del método de Nadador
    @Override
    public void nadar() {
        System.out.println(nombre + " está flotando y nadando en el agua.");
    }
}

// Clase de prueba
public class MainPatoInterfaces {
    public static void main(String[] args) {
        // Instanciar un objeto de Pato
        Pato miPato = new Pato("Lucas");

        // Usar ambos métodos definidos
        miPato.volar();
        miPato.nadar();
    }
}