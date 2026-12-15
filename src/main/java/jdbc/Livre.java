package jdbc;

public class Livre {
    private Integer id;
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible;

    public Livre(String titre, String auteur, int annee, boolean disponible) {
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = disponible;
    }

    public Livre(Integer id, String titre, String auteur, int annee, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
        this.disponible = disponible;
    }

    public Integer getId() { return id; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnnee() { return annee; }
    public boolean isDisponible() { return disponible; }
    public void setId(Integer id) { this.id = id; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return id + " | " + titre + " | " + auteur + " | " + annee + " | "
                + (disponible ? "disponible" : "emprunté");
    }
}
