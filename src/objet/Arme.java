package objet;

import personnage.Personnage;

public class Arme implements Objet{
    private String nom;

    @Override
    Personnage estUtiliseSur(Personnage p){
        return p;
    }
}
