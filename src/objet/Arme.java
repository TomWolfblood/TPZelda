package objet;

import exception.ZeldaException;
import personnage.Personnage;

public class Arme implements Objet{
    private String nom;

    @Override
    public void estUtiliseSur(Personnage p) throws ZeldaException {
        return;
    }
}
