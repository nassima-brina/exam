package org.example.services;


import org.example.entites.Assurance;
import org.example.entites.Contrat;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ContratService extends AbstractFacade<Contrat> {

    public ContratService() {
        super(Contrat.class);
    }


    public List<Contrat> getContratByassurance(Assurance assurance) {
        Session session = null;
        Transaction tx = null;
        List<Contrat> Contrat = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            tx = session.beginTransaction();

            Query<Contrat> query = session.createQuery(
                    "FROM Contrat WHERE assurance = :assurance", Contrat.class);
            query.setParameter("assurance", assurance);
            Contrat= query.list();

            tx.commit();
        } catch (HibernateException e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }

        return Contrat;
    }

}