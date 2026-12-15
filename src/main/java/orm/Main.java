package orm;

public class Main {
    public static void main(String[] args) {
        LivreRepository repository = new LivreRepository();

        repository.findAll().forEach(System.out::println);
        System.out.println("findById(3) : "
                + repository.findById(3).map(Livre::getTitre).orElse("introuvable"));
        System.out.println("findById(99) : "
                + repository.findById(99).map(Livre::getTitre).orElse("introuvable"));
        System.out.println("Camus : "
                + repository.findByAuteur("Albert Camus").size() + " livre(s)");

        Livre nouveau = new Livre("Le Fils du pauvre", "Mouloud Feraoun", 1950, true);
        repository.ajouter(nouveau);
        System.out.println("Nouvel id : " + nouveau.getId());

        System.out.println("Emprunt du livre 1 : " + repository.modifierDisponibilite(1, false));
        System.out.println("Suppression du livre 5 : " + repository.supprimer(5));
        System.out.println("Suppression du livre 99 : " + repository.supprimer(99));

        repository.findAll().forEach(System.out::println);
        HibernateUtil.close();
    }
}
