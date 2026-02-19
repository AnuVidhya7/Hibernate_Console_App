package com.bloodcamp.dao;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.bloodcamp.bean.DonorRegistration;
import com.kce.util.HibernateUtil;

public class DonorRegistrationDAO {

    public DonorRegistration findRegistration(String registrationID) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        DonorRegistration donor =
                session.get(DonorRegistration.class, registrationID);

        session.close();

        return donor;
    }


    public List<DonorRegistration> viewRegistrationsByCampDateAndStatus(
            Date campDate,
            String status,
            String bloodGroup) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "FROM DonorRegistration WHERE campDate = :campDate AND registrationStatus = :status";

        if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
            hql += " AND bloodGroup = :bloodGroup";
        }

        Query<DonorRegistration> query =
                session.createQuery(hql, DonorRegistration.class);

        query.setParameter("campDate", campDate);
        query.setParameter("status", status);

        if (bloodGroup != null && !bloodGroup.trim().isEmpty()) {
            query.setParameter("bloodGroup", bloodGroup);
        }

        List<DonorRegistration> list = query.list();

        session.close();

        return list;
    }


    public boolean insertRegistration(DonorRegistration registration) {

        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            session.save(registration);

            tx.commit();

            return true;

        } catch (Exception e) {

            if (tx != null)
                tx.rollback();

            e.printStackTrace();

            return false;
        }
    }


    public boolean updateRegistrationStatusAndReason(
            String registrationID,
            String newStatus,
            String cancellationReason) {

        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            DonorRegistration donor =
                    session.get(DonorRegistration.class, registrationID);

            if (donor != null) {

                donor.setRegistrationStatus(newStatus);
                donor.setCancellationReason(cancellationReason);

                session.update(donor);

                tx.commit();

                return true;
            }

        } catch (Exception e) {

            if (tx != null)
                tx.rollback();

            e.printStackTrace();
        }

        return false;
    }


    public boolean updateRegistrationStatus(
            String registrationID,
            String newStatus) {

        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();

            DonorRegistration donor =
                    session.get(DonorRegistration.class, registrationID);

            if (donor != null) {

                donor.setRegistrationStatus(newStatus);

                session.update(donor);

                tx.commit();

                return true;
            }

        } catch (Exception e) {

            if (tx != null)
                tx.rollback();

            e.printStackTrace();
        }

        return false;
    }
}
