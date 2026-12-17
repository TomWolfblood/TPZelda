package objet;

import exception.PersonnageMortException;
import exception.ZeldaException;
import personnage.Personnage;
import java.lang.Math;

public class Flacon implements Objet{
    private final int bonusVie;
    private boolean plein = true;

    public Flacon(int vie) {
        bonusVie = vie;
    }

    public void estUtiliseSur(Personnage personnage) throws ZeldaException {
        if(!plein) throw new ZeldaException("Flacon vide");
        if(personnage.getVie() <= 0) throw new PersonnageMortException(personnage);
        if(bonusVie >= 0){
            personnage.gagnerVie(bonusVie);
        } else{
            personnage.perdreVie(Math.abs(bonusVie));
            if(personnage.getVie() <= 0) throw new PersonnageMortException(personnage);
        }
        plein = false;
    }

    @Override
    public String toString() {
        return "Flacon[bonusVie=" + bonusVie + ", plein=" + plein + "]";
    }
}
