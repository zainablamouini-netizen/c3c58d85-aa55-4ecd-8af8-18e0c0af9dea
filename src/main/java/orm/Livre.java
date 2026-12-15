package orm;

import jakarta.persistence.*;

@Entity
@Table(name = "livres")
public class Livre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible;

    @ManyToOne
    @JoinColumn(name = "emprunteur_id")
    private Adherent emprunteur;

    public Livre() {}

    public Livre(String titre, String auteur, int annee, boolean disponible) {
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
    public Adherent getEmprunteur() { return emprunteur; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    public void setEmprunteur(Adherent emprunteur) { this.emprunteur = emprunteur; }

    @Override
    public String toString() {
        return id + " | " + titre + " | " + auteur + " | " + annee + " | "
                + (disponible ? "disponible" : "emprunté");
    }
}
