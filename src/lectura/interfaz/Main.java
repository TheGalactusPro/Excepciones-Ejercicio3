package lectura.interfaz;
import lectura.modelo.*;

public class Main {
    public static void main() {
        try {
            SensorRango sensor = new SensorRango("S-01", 0, 100);
            SistemaAdquisicion sistema = new SistemaAdquisicion();
            System.out.println(sistema.adquirir(sensor, 65));
            System.out.println(sistema.adquirir(sensor, 150));
        } catch (LecturaFueraRango e) {
            System.out.println("Medicion rechazada: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Configuracion invalida: " + e.getMessage());
        } finally {
            System.out.println("Ciclo de adquisicion finalizado");
        }
    }
}