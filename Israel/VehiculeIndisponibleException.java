package Israel;

/** Exception levee lorsqu'un vehicule n'est pas disponible pour la location. */
public class VehiculeIndisponibleException extends Exception {
    public VehiculeIndisponibleException(String message) {
        super(message);
    }
}
