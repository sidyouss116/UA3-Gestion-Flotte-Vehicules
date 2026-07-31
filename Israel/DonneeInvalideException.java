package Israel;

/** Exception levee lorsqu'une donnee du CSV ou d'une operation est invalide. */
public class DonneeInvalideException extends Exception {
    public DonneeInvalideException(String message) {
        super(message);
    }
}
