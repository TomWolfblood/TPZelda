package objet;

import exception.ZeldaException;
import personnage.Personnage;
import java.lang.Math;

public class Flacon implements Objet{
    private int bonusVie;
    private boolean plein = true;

    public Flacon(int vie) {
        bonusVie = vie;
    }

    public void estUtiliseSur(Personnage personnage) throws ZeldaException {
        if(!plein) throw new ZeldaException("Flacon vide");
        if(bonusVie >= 0){
            personnage.gagnerVie(bonusVie);
        } else{
            personnage.perdreVie(Math.abs(bonusVie));
        }
        plein = false;
    }
}
