package mattiapastorini.U2_W3_D1_BE.Exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(Long id) {
        super("L'id: " + id + " non è stato trovato!");
    }
}
