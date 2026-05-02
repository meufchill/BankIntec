package entites;

import java.util.Date;
public class Compte {
    private int code;
    private int nbCompte;
    private float solde;
    private Date createdDate;
    private Date udpatedDate;

    public Compte(int code, int nbCompte, float solde, Date createdDate, Date udpatedDate) {
        this.code = code;
        this.nbCompte = nbCompte;
        this.solde = solde;
        this.createdDate = createdDate;
        this.udpatedDate = udpatedDate;

    }

    public Compte() {
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public int getNbCompte() {
        return nbCompte;
    }

    public void setNbCompte(int nbCompte) {
        this.nbCompte = nbCompte;
    }

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public Date getUdpatedDate() {
        return udpatedDate;
    }

    public void setUdpatedDate(Date udpatedDate) {
        this.udpatedDate = udpatedDate;
    }

    public void verser(float mt) {
        solde += mt;
    }

    public void retirer(float mt) {
        if (mt < solde) solde -= mt;
    }
    public String toString2(){
        return("Code="+code+" Solde="+solde);
    }

    @Override
    public String toString() {
        String s= "Compte{" +
                "code=" + code +
                ", nbCompte=" + nbCompte +
                ", solde=" + solde +
                ", createdDate=" + createdDate +
                ", udpatedDate=" + udpatedDate +
                '}';
        System.out.println(s);
        return s;
    }
}
