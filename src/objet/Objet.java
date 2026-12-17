package objet;

import exception.ZeldaException;
import personnage.Personnage;

public interface Objet{
    void estUtiliseSur(Personnage personnage) throws ZeldaException;
}
