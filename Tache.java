public class Tache {
    private int id;
    private String titre;
    private boolean terminee;

    public Tache(int id, String titre) {
        this.id = id;
        this.titre = titre;
        this.terminee = false;
    }

    public int getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public boolean isTerminee() {
        return terminee;
    }

    public void marquerTerminee() {
        this.terminee = true;
    }

    @Override
    public String toString() {
        String etat = terminee ? "[X]" : "[ ]";
        return id + ". " + etat + " " + titre;
    }
}
