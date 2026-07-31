package Israel;

/** Exception levee lorsqu'un kilometrage fourni est invalide. */
public class KilometrageInvalideException extends Exception {
    public KilometrageInvalideException(String message) {
        super(message);
    }
}
