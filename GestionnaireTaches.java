import java.util.ArrayList;
import java.util.List;

public class GestionnaireTaches {
    private List<Tache> liste = new ArrayList<>();
    private int prochainId = 1;

    public void ajouterTache(String titre) {
        liste.add(new Tache(prochainId++, titre));
    }

    public boolean terminerTache(int id) {
        for (Tache t : liste) {
            if (t.getId() == id) {
                t.marquerTerminee();
                return true;
            }
        }
        return false;
    }

    public List<Tache> getListe() {
        return liste;
    }
}
