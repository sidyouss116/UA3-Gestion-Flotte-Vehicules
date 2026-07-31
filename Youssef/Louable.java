package Youssef;

import Israel.VehiculeIndisponibleException;

/** Interface pour les operations de location. */
public interface Louable {
    double louer(String immatriculation, int nbJours) throws VehiculeIndisponibleException;

    void retourner(String immatriculation, int kmParcourus)
            throws VehiculeIndisponibleException, Israel.KilometrageInvalideException;
}
