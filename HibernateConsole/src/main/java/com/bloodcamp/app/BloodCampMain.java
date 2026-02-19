package com.bloodcamp.app;

import java.sql.Timestamp;
import java.util.Scanner;

import com.bloodcamp.bean.DonorRegistration;
import com.bloodcamp.service.BloodCampService;
import com.kce.util.ValidationException;
import com.kce.util.DonorAlreadyProcessedException;
import com.kce.util.MedicalDeferralException;

public class BloodCampMain {

    private static BloodCampService service =
            new BloodCampService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
            "--- Neighborhood Blood Donation Camp Console ---");

        // REGISTER DONOR
        try {

            DonorRegistration d =
                    new DonorRegistration();

            d.setRegistrationID("RG2008");

            d.setCampDate(
                new java.sql.Date(
                        System.currentTimeMillis()));

            d.setDonorName("Meenakshi Rao");

            d.setAgeYears(28);

            d.setGender("FEMALE");

            d.setContactMobile("9998887771");

            d.setEmail("meenakshi.rao@example.com");

            d.setBloodGroup("O+");

            d.setSelfDeclRecentIllness("NO");

            d.setSelfDeclMedication("NO");

            d.setPreferredArrivalSlot("10:00-11:00");

            d.setRegistrationStatus("REGISTERED");

            d.setCreatedTimestamp(
                    new Timestamp(
                            System.currentTimeMillis()));

            boolean ok =
                    service.registerNewDonor(d);

            if (ok)
                System.out.println(
                        "DONOR REGISTERED SUCCESSFULLY");
            else
                System.out.println(
                        "DONOR REGISTRATION FAILED");

        }
        catch (ValidationException e) {

            System.out.println(
                    "Validation Error: "
                            + e.getMessage());
        }
        catch (Exception e) {

            e.printStackTrace();
        }


        // RECORD SCREENING RESULT
        try {

            Timestamp now =
                    new Timestamp(
                            System.currentTimeMillis());

            boolean ok =
                    service.recordScreeningResult(
                            "RG2008",   // use same ID
                            60.5,
                            13.8,
                            120,
                            78,
                            76,
                            "ELIGIBLE",
                            "",
                            now);

            if (ok)
                System.out.println(
                        "SCREENING RECORDED SUCCESSFULLY");
            else
                System.out.println(
                        "SCREENING FAILED");

        }
        catch (MedicalDeferralException e) {

            System.out.println(
                    "Medical Deferral: "
                            + e.getMessage());
        }
        catch (ValidationException e) {

            System.out.println(
                    "Validation Error: "
                            + e.getMessage());
        }
        catch (DonorAlreadyProcessedException e) {

            System.out.println(
                    "Processing Error: "
                            + e.getMessage());
        }
        catch (Exception e) {

            e.printStackTrace();
        }

        sc.close();

        System.out.println("Program finished.");
    }
}
