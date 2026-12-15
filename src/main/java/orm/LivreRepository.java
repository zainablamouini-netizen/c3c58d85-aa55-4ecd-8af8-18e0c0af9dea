package orm;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class LivreRepository {
    public List<Livre> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Livre l ORDER BY l.id", Livre.class).getResultList();
        }
    }

    public Optional<Livre> findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Livre livre = session.find(Livre.class, id);
            return Optional.ofNullable(livre);
        }
    }

    public List<Livre> findByAuteur(String auteur) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Livre l WHERE l.auteur = :auteur", Livre.class)
                    .setParameter("auteur", auteur)
                    .getResultList();
        }
    }

    public long compterDisponibles() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT COUNT(l) FROM Livre l WHERE l.disponible = true", Long.class)
                    .getSingleResult();
        }
    }

    public List<Livre> publiesApres(int annee) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Livre l WHERE l.annee > :annee ORDER BY l.annee", Livre.class)
                    .setParameter("annee", annee)
                    .getResultList();
        }
    }

    public void ajouter(Livre livre) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.persist(livre);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public boolean modifierDisponibilite(int id, boolean disponible) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Livre livre = session.find(Livre.class, id);
            if (livre == null) {
                tx.commit();
                return false;
            }
            livre.setDisponible(disponible);
            tx.commit();
            return true;
        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public boolean supprimer(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Livre livre = session.find(Livre.class, id);
            if (livre == null) {
                tx.commit();
                return false;
            }
            session.remove(livre);
            tx.commit();
            return true;
        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public void emprunter(int livreId, int adherentId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Livre livre = session.find(Livre.class, livreId);
            Adherent adherent = session.find(Adherent.class, adherentId);
            if (livre == null || adherent == null) {
                tx.rollback();
                return;
            }
            livre.setEmprunteur(adherent);
            livre.setDisponible(false);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) tx.rollback();
            throw e;
        }
    }

    public List<Livre> empruntsDe(String nom) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Livre l WHERE l.emprunteur.nom = :nom", Livre.class)
                    .setParameter("nom", nom)
                    .getResultList();
        }
    }
}
