package Israel;

/** Interface pour le suivi d'entretien / reparation. */
public interface Entretenable {
    void signalerEntretien(String immatriculation) throws DonneeInvalideException;

    void terminerEntretien(String immatriculation) throws DonneeInvalideException;

    void listerVehiculesAEntretenir();
}
