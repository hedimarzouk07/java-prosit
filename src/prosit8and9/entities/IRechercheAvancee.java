package prosit8and9.entities;

import java.util.List;

public interface IRechercheAvancee<T> {

    List<T> rechercherParDepartement(String nomDepartement);
}