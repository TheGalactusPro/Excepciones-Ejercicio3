package lectura.modelo;

public class SistemaAdquisicion {

    public String adquirir(SensorRango sensor, double valor)
            throws LecturaFueraRango {

        sensor.registrarLectura(valor);

        return "Lectura aceptada: " + sensor.getLecturaActual();
    }
}