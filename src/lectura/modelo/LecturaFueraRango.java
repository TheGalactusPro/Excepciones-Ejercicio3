package lectura.modelo;

public class LecturaFueraRango extends Exception {

    public LecturaFueraRango(String mensaje) {
        super(mensaje);
    }
}