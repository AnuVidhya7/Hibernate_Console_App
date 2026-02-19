package com.bloodcamp.service;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.bloodcamp.bean.DonorRegistration;
import com.bloodcamp.bean.ScreeningResult;
import com.bloodcamp.dao.DonorRegistrationDAO;
import com.bloodcamp.dao.ScreeningResultDAO;
import com.kce.util.HibernateUtil;
import com.kce.util.ValidationException;
import com.kce.util.DonorAlreadyProcessedException;
import com.kce.util.MedicalDeferralException;

public class BloodCampService {

    private static final List<String> ALLOWED_GENDERS =
            Arrays.asList("MALE", "FEMALE", "OTHER");

    private static final List<String> ALLOWED_BLOOD_GROUPS =
            Arrays.asList("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-");

    private static final List<String> YES_NO_OPTIONS =
            Arrays.asList("YES", "NO");

    private DonorRegistrationDAO donorDao =
            new DonorRegistrationDAO();

    private ScreeningResultDAO screeningDao =
            new ScreeningResultDAO();
    public DonorRegistration viewRegistrationDetails(
            String registrationID) {

        if (registrationID == null)
            return null;

        return donorDao.findRegistration(registrationID);
    }
    public List<DonorRegistration>
    viewRegistrationsByCampDateAndStatus(
            Date campDate,
            String status,
            String bloodGroup) {

        if (campDate == null || status == null)
            return null;

        return donorDao
                .viewRegistrationsByCampDateAndStatus(
                        campDate,
                        status,
                        bloodGroup);
    }
    public boolean registerNewDonor(
            DonorRegistration registration)
            throws ValidationException {

        validateDonor(registration);

        if (donorDao.findRegistration(
                registration.getRegistrationID()) != null) {

            throw new ValidationException(
                    "Duplicate registration ID");
        }

        return donorDao.insertRegistration(registration);
    }
    public boolean cancelRegistration(
            String registrationID,
            String reason)
            throws ValidationException,
            DonorAlreadyProcessedException {

        if (registrationID == null ||
                registrationID.trim().isEmpty()) {

            throw new ValidationException(
                    "Registration ID cannot be blank");
        }

        DonorRegistration registration =
                donorDao.findRegistration(registrationID);

        if (registration == null)
            return false;

        if (screeningDao
                .findScreeningByRegistration(registrationID)
                != null) {

            throw new DonorAlreadyProcessedException(
                    "Donor already screened");
        }

        return donorDao
                .updateRegistrationStatusAndReason(
                        registrationID,
                        "CANCELLED",
                        reason);
    }
    public boolean recordScreeningResult(
            String registrationID,
            double weightKg,
            double hemoglobin,
            int systolic,
            int diastolic,
            int pulse,
            String decision,
            String deferralReason,
            Timestamp screeningTime)

            throws ValidationException,
            DonorAlreadyProcessedException,
            MedicalDeferralException {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        try {

            DonorRegistration registration =
                    session.get(
                            DonorRegistration.class,
                            registrationID);

            if (registration == null)
                return false;

            int screeningID =
                    screeningDao.generateScreeningID();

            ScreeningResult result =
                    new ScreeningResult();

            result.setScreeningID(screeningID);
            result.setRegistrationID(registrationID);
            result.setWeightKg(weightKg);
            result.setHemoglobin(hemoglobin);
            result.setSystolicBP(systolic);
            result.setDiastolicBP(diastolic);
            result.setPulseRate(pulse);
            result.setScreeningDecision(decision);
            result.setDeferralReason(deferralReason);
            result.setResultStatus("SUBMITTED");

            session.save(result);

            String newStatus =
                    decision.equalsIgnoreCase("ELIGIBLE")
                            ? "SCREENED_ELIGIBLE"
                            : "SCREENED_DEFERRED";

            registration.setRegistrationStatus(newStatus);

            session.update(registration);

            tx.commit();

            return true;

        } catch (Exception e) {

            tx.rollback();

            e.printStackTrace();

            return false;

        } finally {

            session.close();
        }
    }
    public boolean markDonationCompleted(
            String registrationID,
            double volumeCollectedMl,
            String reactionNotes)
            throws ValidationException,
            DonorAlreadyProcessedException {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        try {

            ScreeningResult result =
                    screeningDao
                            .findScreeningByRegistration(
                                    registrationID);

            if (result == null)
                return false;

            result.setDonationCompletedFlag("YES");

            result.setVolumeCollectedMl(
                    volumeCollectedMl);

            result.setImmediateReactionNotes(
                    reactionNotes);

            session.update(result);

            DonorRegistration reg =
                    session.get(
                            DonorRegistration.class,
                            registrationID);

            reg.setRegistrationStatus("DONATED");

            session.update(reg);

            tx.commit();

            return true;

        } catch (Exception e) {

            tx.rollback();

            return false;

        } finally {

            session.close();
        }
    }
    public boolean adjustScreeningMeasurements(
            int screeningID,
            double newWeightKg,
            double newHemoglobin,
            int newSystolic,
            int newDiastolic,
            int newPulse,
            String newDecision,
            String newDeferralReason)
            throws ValidationException {

        ScreeningResult result =
                screeningDao
                        .findScreeningById(screeningID);

        if (result == null)
            return false;

        result.setWeightKg(newWeightKg);
        result.setHemoglobin(newHemoglobin);

        return screeningDao
                .updateScreeningResult(result);
    }
    public Map<String, Integer>
    getCampSummaryByBloodGroup(Date campDate)
            throws ValidationException {

        return screeningDao
                .computeCampSummaryByBloodGroup(
                        campDate);
    }

    private void validateDonor(
            DonorRegistration registration)
            throws ValidationException {

        if (registration.getRegistrationID() == null)
            throw new ValidationException(
                    "Registration ID required");

        if (!ALLOWED_GENDERS.contains(
                registration.getGender().toUpperCase()))
            throw new ValidationException(
                    "Invalid gender");

        if (!ALLOWED_BLOOD_GROUPS.contains(
                registration.getBloodGroup().toUpperCase()))
            throw new ValidationException(
                    "Invalid blood group");
    }
}
