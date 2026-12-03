package joueur;

import java.util.Objects;

public class Joueur {
    private static final String OR = "OR";
    private static final String ARGENT = "ARGENT";
    private static final String BRONZE = "BRONZE";

    private String nom;
    private int nombreParties = 0;
    private int nombreVictoires = 0;

    public Joueur() {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Nom null ou vide");
        }
        this.nom = "John DOE";
    }

    public Joueur(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Nom null ou vide");
        }
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNombreParties() {
        return nombreParties;
    }

    public int getNombreVictoires() {
        return nombreVictoires;
    }

    public void gagne(){
        nombreVictoires++;
        nombreParties++;
    }

    public void perd(){
        nombreParties++;
    }

    String getNiveau(){
        double res = (double) this.nombreVictoires / this.nombreParties;
        if (res >= 0.8){
            return OR;
        }
        else if (res <= 0.5){
            return BRONZE;
        }
        else {
            return ARGENT;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Joueur joueur = (Joueur) o;
        return Objects.equals(getNom(), joueur.getNom());
    }

    @Override
    public String toString() {
        return "Joueur{" + "nom='" + nom + '\'' + ", nombreParties=" + nombreParties + ", nombreVictoires=" + nombreVictoires + '}';
    }
}
