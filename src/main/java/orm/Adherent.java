package orm;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "adherents")
public class Adherent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    @OneToMany(mappedBy = "emprunteur")
    private List<Livre> emprunts = new ArrayList<>();

    public Adherent() {}

    public Adherent(String nom) {
        this.nom = nom;
    }

    public Integer getId() { return id; }
    public String getNom() { return nom; }
    public List<Livre> getEmprunts() { return emprunts; }
}
