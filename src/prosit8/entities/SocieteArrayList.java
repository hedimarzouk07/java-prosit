package prosit8.entities;

import java.util.*;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {

    private ArrayList<Employe> list;

    public SocieteArrayList() {
        list = new ArrayList<>();
    }

    @Override
    public void ajouterEmploye(Employe e) {
        list.add(e);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : list) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe e) {
        return list.contains(e);
    }

    @Override
    public void supprimerEmploye(Employe e) {
        list.remove(e);
    }

    @Override
    public void displayEmploye() {
        if (list.isEmpty()) {
            System.out.println("Liste vide");
            return;
        }

        for (Employe e : list) {
            System.out.println(e);
        }
    }

    @Override
    public void trierEmployeParId() {
        Collections.sort(list);
    }

    @Override
    public void trierEmployeParNomDepartementEtGrade() {
        Collections.sort(list, new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {

                int dep = e1.getNomDepartement().compareTo(e2.getNomDepartement());
                if (dep != 0) {
                    return dep;
                }

                int grade = e1.getGrade() - e2.getGrade();
                if (grade != 0) {
                    return grade;
                }

                return e1.getNom().compareTo(e2.getNom());
            }
        });
    }

    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {

        List<Employe> result = new ArrayList<>();

        for (Employe e : list) {
            if (e.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                result.add(e);
            }
        }

        return result;
    }
}