package lectura.modelo;

public class SensorRango {

    private String codigo;
    private double minimo;
    private double maximo;
    private double lecturaActual;

    public SensorRango(String codigo, double minimo, double maximo) {

        if (minimo >= maximo) {
            throw new IllegalArgumentException("El minimo debe ser menor que el maximo");
        }
        this.codigo = codigo;
        this.minimo = minimo;
        this.maximo = maximo;
        this.lecturaActual = 0;
    }

    public void registrarLectura(double nuevaLectura)
            throws LecturaFueraRango {

        if (nuevaLectura < minimo || nuevaLectura > maximo) {

            throw new LecturaFueraRango("Lectura " + nuevaLectura + " fuera de rango");
        }

        lecturaActual = nuevaLectura;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getLecturaActual() {
        return lecturaActual;
    }
}