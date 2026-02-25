package examen4.excepciones;

public class ApuestaEnNegativo extends RuntimeException {
    public ApuestaEnNegativo(String message) {
        super(message);
    }
}
