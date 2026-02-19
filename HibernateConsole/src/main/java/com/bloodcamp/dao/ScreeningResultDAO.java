package com.bloodcamp.dao;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.bloodcamp.bean.ScreeningResult;
import com.kce.util.HibernateUtil;

public class ScreeningResultDAO {

    public int generateScreeningID() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query query =
            session.createNativeQuery(
                "SELECT SCREENING_ID_SEQ.NEXTVAL FROM dual");

        int id = ((Number) query.getSingleResult()).intValue();

        session.close();

        return id;
    }


    public boolean insertScreeningResult(ScreeningResult result) {

        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.save(result);

            tx.commit();

            return true;

        } catch (Exception e) {

            if (tx != null)
                tx.rollback();

            e.printStackTrace();

            return false;
        }
    }


    public ScreeningResult findScreeningByRegistration(
            String registrationID) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Query<ScreeningResult> query =
                session.createQuery(
                    "FROM ScreeningResult WHERE registrationID = :regID",
                    ScreeningResult.class);

        query.setParameter("regID", registrationID);

        ScreeningResult result = query.uniqueResult();

        session.close();

        return result;
    }


    public ScreeningResult findScreeningById(int screeningID) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        ScreeningResult result =
                session.get(ScreeningResult.class, screeningID);

        session.close();

        return result;
    }


    public boolean updateScreeningResult(ScreeningResult result) {

        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.update(result);

            tx.commit();

            return true;

        } catch (Exception e) {

            if (tx != null)
                tx.rollback();

            e.printStackTrace();

            return false;
        }
    }


    public Map<String, Integer> computeCampSummaryByBloodGroup(
            Date campDate) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Query<Object[]> query =
                session.createQuery(
                        "SELECT bloodGroup, COUNT(*) " +
                        "FROM DonorRegistration " +
                        "WHERE campDate = :campDate " +
                        "GROUP BY bloodGroup",
                        Object[].class);

        query.setParameter("campDate", campDate);

        List<Object[]> list = query.list();

        Map<String, Integer> map = new HashMap<>();

        for (Object[] row : list) {

            map.put(
                (String) row[0],
                ((Long) row[1]).intValue()
            );
        }

        session.close();

        return map;
    }
}
