package entites;

import java.util.Date;

public class Personne {
    private int id;
    private String nom;
    private String prenom;
    private int age;
    private String adresse;
    private String phone;
    private Date naissance;
    private Date createDate;
    private Date updatedDate;

    public Personne(int id, String nom, String prenom, int age, String adresse, String phone, Date naissance, Date createDate, Date updatedDate) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.adresse = adresse;
        this.phone = phone;
        this.naissance = naissance;
        this.createDate = createDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Date getNaissance() {
        return naissance;
    }

    public void setNaissance(Date naissance) {
        this.naissance = naissance;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    public Personne() {
    }

    @Override
    public String toString() {
        String s= "Personne{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", age=" + age +
                ", adresse='" + adresse + '\'' +
                ", phone='" + phone + '\'' +
                ", naissance=" + naissance +
                ", createDate=" + createDate +
                ", updatedDate=" + updatedDate +
                '}';
        System.out.println(s);
        return s;
    }
}
