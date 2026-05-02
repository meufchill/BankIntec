package entites;

import java.util.Date;

public class CompteSimple extends Compte {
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

    public CompteSimple(int code, int nbCompte, float solde, Date createdDate, Date udpatedDate, float decouvert) {
        super(code, nbCompte, solde, createdDate, udpatedDate);
        this.decouvert = decouvert;
    }

    public CompteSimple(float decouvert) {
        this.decouvert = decouvert;
    }

    @Override
    public String toString() {
        String s = "CompteSimple{" +
                "decouvert=" + decouvert +
                '}';
        System.out.println(s);
        return s;
    }
}



