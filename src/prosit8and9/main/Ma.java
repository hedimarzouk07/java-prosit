package prosit8and9.main;

import prosit8and9.entities.*;

public class Ma {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ahmed", "IT", 2);
        Employe e2 = new Employe(2, "Sami", "Ben", "RH", 1);
        Employe e3 = new Employe(3, "Ali", "Hassan", "IT", 3);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("=== LISTE ===");
        societe.displayEmploye();

        System.out.println("\n=== RECHERCHE Ali ===");
        System.out.println(societe.rechercherEmploye("Ali"));

        System.out.println("\n=== TRI ID ===");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n=== TRI DEPT / GRADE / NOM ===");
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n=== RECHERCHE OBJET ===");
        System.out.println(societe.rechercherEmploye(new Employe(1, "Ali", "Ahmed", "IT", 2)));
    }
}