package com.trainapp.dao;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.trainapp.model.User;
import com.trainapp.util.HibernateUtil;
public class Userdao {
	public void setUserStatus(int userId, boolean isActive) {
	    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
	        Transaction tx = session.beginTransaction();
	        User user = session.get(User.class, userId);
	        user.setActive(isActive);
	        session.update(user);
	        tx.commit();
	    }
	}

	public User checkLogin(String email, String password) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<User> query = session.createQuery(
            "FROM User WHERE email = :email AND password = :password", User.class);
        query.setParameter("email", email);
        query.setParameter("password", password);

        User user = null;
        try {
            user = query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }

        return user;
    }
}
