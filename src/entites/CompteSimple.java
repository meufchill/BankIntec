package entites;

import java.util.Date;

public class CompteSimple extends Compte{
    private float decouvert;

    public CompteSimple() {
    }

    public float getDecouvert() {
        return decouvert;
    }

    public void setDecouvert(float decouvert) {
        this.decouvert = decouvert;
    }

    @Override
    public void retirer(float mt) {
        super.retirer(mt);
    }

    public CompteSimple(int code, int nbCompte, float solde, Date createdDate, Date udpatedDate) {
        super(code, nbCompte, solde, createdDate, udpatedDate);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}



