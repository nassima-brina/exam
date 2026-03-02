package org.example.services;


import org.example.entites.Assurance;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AssuranceService extends AbstractFacade<Assurance> {

    public AssuranceService() {
        super(Assurance.class);
    }

    // Rechercher une assurance par son type

    public List<Assurance> getAssuranceBytype( String type) {
        Session session = null;
        Transaction tx = null;
        List<Assurance> assurance = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Query<Assurance> query = session.createQuery(
                    "FROM Assurance WHERE type = :type", Assurance.class);
            query.setParameter("type", type);
             assurance= query.list();

            tx.commit();
        } catch (HibernateException e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }

        return assurance ;
    }
}