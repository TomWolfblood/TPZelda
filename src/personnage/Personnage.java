package personnage;

import exception.PersonnageMortException;
import exception.ZeldaException;
import objet.Objet;
import java.util.ArrayList;

public class Personnage {
    private final String nom;
    private int vie = 10;
    private Objet objetTenu = null;
    private ArrayList<Objet> sac = new ArrayList<>();

    public Personnage(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public int getVie() {
        return vie;
    }

    public void gagnerVie(int v){
        vie += v;
    }

    public void perdreVie(int v){
        vie -= v;
    }

    public void prendre(Objet objet) throws ZeldaException{
        if (vie <= 0) throw new PersonnageMortException(this);
        sac.add(objet);
    }

    public void poser(Objet objet){
        sac.remove(objet);
    }

    public void saisir(Objet objet) throws ZeldaException{
        if (vie <= 0) throw new PersonnageMortException(this);
        if(!sac.contains(objet)) throw new ZeldaException("T'as pas l'objet pelo");
        if (objetTenu == null){
            objetTenu = objet;
            sac.remove(objet);
        }else {
            sac.add(objetTenu);
            objetTenu = objet;
        }
    }

    public void utiliserObjetSur(Personnage personnage) throws ZeldaException {
        if(vie <= 0) throw new PersonnageMortException(this);
        objetTenu.estUtiliseSur(personnage);
    }

    @Override
    public String toString() {
        if (objetTenu == null) {
            return "Personnage [nom=" + nom + ", vie=" + vie + ", objetTenu=" + "null]";
        }else {
            return "Personnage [nom=" + nom + ", vie=" + vie + ", objetTenu=" + objetTenu.toString() + "]";
        }
    }
}
