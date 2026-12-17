package exception;

import personnage.Personnage;

public class PersonnageMortException extends ZeldaException {
    private Personnage leMort;

    public PersonnageMortException(Personnage p) {
        super(p.getNom() + "est mort");
        leMort = p;
    }

    public Personnage getLeMort() {
        return leMort;
    }
}
