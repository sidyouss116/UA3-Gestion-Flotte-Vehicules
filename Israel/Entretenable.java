package Israel;

// Interface pour gerer lentretien des vehicules
public interface Entretenable {
    void signalerEntretien(String immatriculation) throws DonneeInvalideException;

    void terminerEntretien(String immatriculation) throws DonneeInvalideException;

    void listerVehiculesAEntretenir();
}
