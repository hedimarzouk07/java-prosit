package prosit8.main;

import prosit8.entities.*;
import java.util.List;

public class Ma {

    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        societe.ajouterEmploye(new Employe(3, "Ali", "Ahmed", "IT", 2));
        societe.ajouterEmploye(new Employe(1, "Mohamed", "Salah", "RH", 1));
        societe.ajouterEmploye(new Employe(2, "Sami", "Ben", "IT", 3));
        societe.ajouterEmploye(new Employe(4, "Karim", "Ali", "Finance", 2));

        System.out.println("=== Liste des employés ===");
        societe.displayEmploye();

        System.out.println("\nRecherche Ali : " + societe.rechercherEmploye("Ali"));

        System.out.println("\n=== Tri par ID ===");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n=== Tri par Département / Grade / Nom ===");
        societe.trierEmployeParNomDepartementEtGrade();
        societe.displayEmploye();

        System.out.println("\n=== Employés du département IT ===");
        List<Employe> listeIT = societe.rechercherParDepartement("IT");

        for (Employe e : listeIT) {
            System.out.println(e);
        }
    }
}