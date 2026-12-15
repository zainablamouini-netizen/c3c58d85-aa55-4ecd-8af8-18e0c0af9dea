package orm;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class BonusMain {
    public static void main(String[] args) {
        Adherent salma;
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            salma = new Adherent("Salma");
            session.persist(salma);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }

        LivreRepository repository = new LivreRepository();
        repository.emprunter(1, salma.getId());
        repository.emprunter(4, salma.getId());

        System.out.println("Emprunts de Salma :");
        for (Livre livre : repository.empruntsDe("Salma")) {
            System.out.println(livre);
        }

        HibernateUtil.close();
    }
}
