package com.trainapp.dao;

import com.trainapp.model.Billet;
import com.trainapp.model.User;
import com.trainapp.util.HibernateUtil;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class BilletDAO {

    // ✅ Récupérer un billet par ID
    public Billet getBilletById(int billetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Billet.class, billetId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ✅ Ajouter un nouveau billet
    public void ajouterBillet(Billet billet) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(billet);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ✅ Mettre à jour un billet
    public void updateBillet(Billet billet) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            session.update(billet);
            tx.commit();
        }
    }

    // ✅ Marquer comme annulé
    public void demanderAnnulation(int billetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Billet billet = session.get(Billet.class, billetId);
            billet.setStatut("annulé");
            session.update(billet);
            tx.commit();
        }
    }

    // ✅ Récupérer les billets utilisés par un utilisateur
    public List<Billet> getBilletsUtilisesByUser(User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Billet> query = session.createQuery(
            		"FROM Billet WHERE user = :user AND statut = 'utilisé'", Billet.class);
            query.setParameter("user", user);
            return query.list();
        }
    }

    // ✅ Récupérer tous les billets d’un utilisateur
    public List<Billet> getBilletsByUser(User user) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Billet> query = session.createQuery(
                "FROM Billet WHERE user = :user", Billet.class);
            query.setParameter("user", user);
            return query.list();
        }
    }

    // ✅ Récupérer tous les billets
    public List<Billet> getAllBillets() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Billet", Billet.class).list();
        }
    }

    // ✅ Supprimer un billet
    public void deleteBillet(int billetId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            Billet billet = session.get(Billet.class, billetId);
            if (billet != null) {
                session.delete(billet);
                tx.commit();
            }
        }
    }
}
