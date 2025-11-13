package com.trainapp.dao;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.trainapp.model.Trajet;
import com.trainapp.util.HibernateUtil;

public class TrajetDAO {

    // ✅ Rechercher un trajet par départ et destination
    public List<Trajet> rechercherTrajets(String depart, String destination) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Trajet> query = session.createQuery("FROM Trajet WHERE depart = :dep AND destination = :dest", Trajet.class);
        query.setParameter("dep", depart);
        query.setParameter("dest", destination);
        return query.list();
    }

    // ✅ Trouver un trajet par son ID
    public Trajet findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return session.get(Trajet.class, id);
    }

    // ✅ Mettre à jour un trajet
    public static void updateTrajet(Trajet trajet) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(trajet);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
    public List<Trajet> rechercherTrajetsParDateDepartDepartDestination(Date dateDepart, String depart, String destination) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Trajet> query = session.createQuery(
            "FROM Trajet WHERE date_depart = :dateDep AND depart = :dep AND destination = :dest", Trajet.class);
        query.setParameter("dateDep", dateDepart);
        query.setParameter("dep", depart);
        query.setParameter("dest", destination);
        return query.list();
    }

    // ✅ Ajouter un nouveau trajet
    public void saveTrajet(Trajet trajet) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(trajet);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ✅ Supprimer un trajet par ID
    public void deleteTrajet(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Trajet trajet = session.get(Trajet.class, id);
            if (trajet != null) {
                tx = session.beginTransaction();
                session.delete(trajet);
                tx.commit();
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ✅ Récupérer tous les trajets
    public static List<Trajet> getAllTrajets() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Trajet> query = session.createQuery("FROM Trajet", Trajet.class);
        return query.list();
    }
}
