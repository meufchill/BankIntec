package entites;

import java.util.Date;

public class CompteEpargne extends Compte {
    private float taux;

    public CompteEpargne(float taux) {
        this.taux = taux;
    }

    public CompteEpargne() {
    }

    public float getTaux() {
        return taux;
    }

    public CompteEpargne(int code, int nbCompte, float solde, Date createdDate, Date udpatedDate, float taux) {
        super(code, nbCompte, solde, createdDate, udpatedDate);
        this.taux = taux;
    }

    public void setTaux(float taux) {
        this.taux = taux;
    }

    @Override
    public String toString() {
        String s= "CompteEpargne{" +
                "taux=" + taux +
                '}';
        System.out.println(s);
        return s;
    }
}

