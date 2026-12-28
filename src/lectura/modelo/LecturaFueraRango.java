package lectura.modelo;

public class LecturaFueraRango extends RuntimeException {
  public LecturaFueraRango(String message) {
    super(message);
  }
}
