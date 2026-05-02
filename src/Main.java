import entites.*;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("welcome to your ....");
        // creation des object:
        Compte C1 = new Compte(00200, 3, 100000, new Date(), new Date());
        Compte C2 = new Compte(00201, 3, 200000, new Date(), new Date());
        Compte C3 = new Compte(00203, 3, 300000, new Date(), new Date());
        Compte C4 = new Compte(00204, 3, 400000, new Date(), new Date());
        Compte C5 = new Compte(00205, 3, 500000, new Date(), new Date());

        C1.toString();
        C2.toString();
        C3.toString();
        C4.toString();
        C5.toString();

        CompteSimple cs1 = new CompteSimple(00300, 3, 10000, new Date(), new Date(), 1000);
        CompteSimple cs2 = new CompteSimple(00301, 3, 20000, new Date(), new Date(), 2000);
        CompteSimple cs3 = new CompteSimple(00303, 3, 30000, new Date(), new Date(), 3000);
        CompteSimple cs4 = new CompteSimple(00304, 3, 40000, new Date(), new Date(), 4000);
        CompteSimple cs5 = new CompteSimple(00305, 3, 50000, new Date(), new Date(), 5000);

        cs1.toString();
        cs2.toString();
        cs3.toString();
        cs4.toString();
        cs5.toString();

        CompteEpargne ce1 = new CompteEpargne(00100, 3,10000, new Date(),new Date(),20 );
        CompteEpargne ce2 = new CompteEpargne(00101, 3,20000, new Date(),new Date(),30 );
        CompteEpargne ce3 = new CompteEpargne(00102, 3,30000, new Date(),new Date(),40 );
        CompteEpargne ce4 = new CompteEpargne(00103, 3,40000, new Date(),new Date(),50 );
        CompteEpargne ce5 = new CompteEpargne(00104, 3,50000, new Date(),new Date(),60 );

        ce1.toString();
        ce2.toString();
        ce3.toString();
        ce4.toString();
        ce5.toString();

        ComptePayant cp1 = new ComptePayant(00600, 3, 60000, new Date(), new Date());
        ComptePayant cp2 = new ComptePayant(00601, 3, 70000, new Date(), new Date());
        ComptePayant cp3 = new ComptePayant(00603, 3, 80000, new Date(), new Date());
        ComptePayant cp4 = new ComptePayant(00604, 3, 90000, new Date(), new Date());
        ComptePayant cp5 = new ComptePayant(00605, 3, 100000, new Date(), new Date());

        cp1.toString();
        cp2.toString();
        cp3.toString();
        cp4.toString();
        cp5.toString();

        Personne p1 = new Personne(1100, "MAIGA", "DJENEBA",1, "GOLF", "92879678", new Date(),new Date(),new Date());
        Personne p2 = new Personne(1101, "MAIGA", "DJENEBA",1, "GOLF", "75624403", new Date(),new Date(),new Date());
        Personne p3 = new Personne(1102, "MAIGA", "DJENEBA",1, "GOLF", "92879678", new Date(),new Date(),new Date());
        Personne p4 = new Personne(1103, "MAIGA", "DJENEBA",1, "GOLF", "92879678", new Date(),new Date(),new Date());
        Personne p5 = new Personne(1104, "MAIGA", "DJENEBA",1, "GOLF", "92879678", new Date(),new Date(),new Date());

        p1.toString();
        p2.toString();
        p3.toString();
        p4.toString();
        p5.toString();






    }
}