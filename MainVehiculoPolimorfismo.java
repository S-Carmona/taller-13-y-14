// Clase base
class Vehiculo {
    public void mover() {
        System.out.println("El vehículo se está desplazando.");
    }
}

// Clase derivada Coche
class Coche extends Vehiculo {
    @Override
    public void mover() {
        System.out.println("El coche avanza rápido por la carretera usando el motor.");
    }
}

// Clase derivada Bicicleta
class Bicicleta extends Vehiculo {
    @Override
    public void mover() {
        System.out.println("La bicicleta avanza con el pedaleo en la ciclorruta.");
    }
}

// Clase de prueba
public class MainVehiculoPolimorfismo {
    public static void main(String[] args) {
        // Declaración de una única variable de referencia de la clase base
        Vehiculo miVehiculo;

        // Apuntar al objeto Coche y ejecutar su método
        miVehiculo = new Coche();
        System.out.println("--- Comportamiento del Coche ---");
        miVehiculo.mover();

        // Reasignar la referencia al objeto Bicicleta y ejecutar su método
        miVehiculo = new Bicicleta();
        System.out.println("\n--- Comportamiento de la Bicicleta ---");
        miVehiculo.mover();
    }
}