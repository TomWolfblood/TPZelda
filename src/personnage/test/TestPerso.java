package personnage.test;

import exception.PersonnageMortException;
import exception.ZeldaException;
import objet.Flacon;
import personnage.Personnage;

public class TestPerso {
    public static void main(String[] args) {
        Personnage zelda = new Personnage("Zelda");
        System.out.println(zelda);
        Personnage link = new Personnage("Link");
        System.out.println(link);
        Flacon soupe = new Flacon(5); // miam miam
        Flacon cyanure = new Flacon(-15); // beurk, pas bon
        try {
            zelda.prendre(soupe);
            System.out.println("Zelda prend la soupe : "+soupe);
            link.prendre(cyanure);
            System.out.println("Link prend le cyanure : "+cyanure);
            zelda.saisir(soupe); // Elle tient le flacon de soupe
            System.out.println("Zelda a saisi l'objet "+soupe);
            zelda.utiliserObjetSur(zelda); // donc, elle utilise la soupe
            System.out.println("Zelda a bu sa soupe");
            System.out.println(zelda);
// Et si elle essayait de reboire le même flacon ?
            try {
                System.out.println("Zelda réutilise le même flacon...");
                zelda.utiliserObjetSur(zelda);
                System.out.println(zelda); // s'affiche seulement si pasd'exception
            }
            catch (ZeldaException e) {
                e.printStackTrace();
            }
            System.out.println("Link fait boire du cynanure à Zelda...");
            link.saisir(cyanure);
            link.utiliserObjetSur(zelda);
            System.out.println(zelda);}
        catch (PersonnageMortException e) {
            // L'un des 2 personnages est mort
            System.out.println(e.getLeMort().getNom()+" est mort...");
        } catch (ZeldaException e) {
            e.printStackTrace();
        }
    }
}