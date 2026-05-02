package entites;

import java.util.Date;

public class ComptePayant extends Compte {
    public ComptePayant(int code, int nbCompte, float solde, Date createdDate, Date udpatedDate) {
        super(code, nbCompte, solde, createdDate, udpatedDate);
    }

    public ComptePayant() {
    }

    @Override
    public String toString() {
        return "ComptePayant{}";
    }
}
