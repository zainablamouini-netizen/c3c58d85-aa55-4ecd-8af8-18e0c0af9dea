package jdbc;

public class Main {
    public static void main(String[] args) {
        LivreDao dao = new LivreDao();

        dao.findAll().forEach(System.out::println);

        System.out.println("findById(3) : "
                + dao.findById(3).map(Livre::getTitre).orElse("introuvable"));
        System.out.println("findById(99) : "
                + dao.findById(99).map(Livre::getTitre).orElse("introuvable"));
        System.out.println("Camus : " + dao.findByAuteur("Albert Camus").size() + " livre(s)");

        Livre nouveau = new Livre("Le Fils du pauvre", "Mouloud Feraoun", 1950, true);
        dao.ajouter(nouveau);
        System.out.println("Nouvel id : " + nouveau.getId());

        System.out.println("Emprunt du livre 1 : " + dao.modifierDisponibilite(1, false));
        System.out.println("Suppression du livre 5 : " + dao.supprimer(5));
        System.out.println("Suppression du livre 99 : " + dao.supprimer(99));

        dao.findAll().forEach(System.out::println);
    }
}
