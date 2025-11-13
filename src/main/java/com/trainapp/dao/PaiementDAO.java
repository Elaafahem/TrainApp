package com.trainapp.dao;

import com.trainapp.model.Paiement;
import com.trainapp.model.Billet;
import com.trainapp.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class PaiementDAO {

    // ✅ Ajouter un paiement avec un billet lié
    public void ajouterPaiementAvecBillet(Paiement paiement, Billet billet) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(billet);
            session.save(paiement);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ✅ Obtenir tous les paiements d’un utilisateur
    public List<Paiement> getPaiementsParUserId(Long userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Paiement WHERE user.id = :userId", Paiement.class)
                          .setParameter("userId", userId)
                          .list();
        }
    }

    // ✅ Trouver un paiement par ID
    public Paiement getPaiementById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Paiement.class, id);
        }
    }
}
