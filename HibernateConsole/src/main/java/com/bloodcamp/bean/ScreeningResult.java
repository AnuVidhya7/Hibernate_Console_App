package com.bloodcamp.bean;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Timestamp;

@Entity
@Table(name = "SCREENING_RESULT_TBL")
public class ScreeningResult {

    @Id
    @Column(name = "SCREENING_ID")
    private int screeningID;

    @Column(name = "REGISTRATION_ID")
    private String registrationID;

    @Column(name = "SCREENING_TIMESTAMP")
    private Timestamp screeningTimestamp;

    @Column(name = "WEIGHT_KG")
    private double weightKg;

    @Column(name = "HEMOGLOBIN")
    private double hemoglobin;

    @Column(name = "SYSTOLIC_BP")
    private int systolicBP;

    @Column(name = "DIASTOLIC_BP")
    private int diastolicBP;

    @Column(name = "PULSE_RATE")
    private int pulseRate;

    @Column(name = "SCREENING_DECISION")
    private String screeningDecision;

    @Column(name = "DEFERRAL_REASON")
    private String deferralReason;

    @Column(name = "DONATION_COMPLETED_FLAG")
    private String donationCompletedFlag;

    @Column(name = "VOLUME_COLLECTED")
    private double volumeCollectedMl;

    @Column(name = "REGISTRATION_STATUS")
    private String registrationStatus;

    @Column(name = "IMMEDIATE_REACTION_NOTES")
    private String immediateReactionNotes;

    @Column(name = "RESULT_STATUS")
    private String resultStatus;

    // Getters and Setters

    public int getScreeningID() {
        return screeningID;
    }

    public void setScreeningID(int screeningID) {
        this.screeningID = screeningID;
    }

    public String getRegistrationID() {
        return registrationID;
    }

    public void setRegistrationID(String registrationID) {
        this.registrationID = registrationID;
    }

    public Timestamp getScreeningTimestamp() {
        return screeningTimestamp;
    }

    public void setScreeningTimestamp(Timestamp screeningTimestamp) {
        this.screeningTimestamp = screeningTimestamp;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    public double getHemoglobin() {
        return hemoglobin;
    }

    public void setHemoglobin(double hemoglobin) {
        this.hemoglobin = hemoglobin;
    }

    public int getSystolicBP() {
        return systolicBP;
    }

    public void setSystolicBP(int systolicBP) {
        this.systolicBP = systolicBP;
    }

    public int getDiastolicBP() {
        return diastolicBP;
    }

    public void setDiastolicBP(int diastolicBP) {
        this.diastolicBP = diastolicBP;
    }

    public int getPulseRate() {
        return pulseRate;
    }

    public void setPulseRate(int pulseRate) {
        this.pulseRate = pulseRate;
    }

    public String getScreeningDecision() {
        return screeningDecision;
    }

    public void setScreeningDecision(String screeningDecision) {
        this.screeningDecision = screeningDecision;
    }

    public String getDeferralReason() {
        return deferralReason;
    }

    public void setDeferralReason(String deferralReason) {
        this.deferralReason = deferralReason;
    }

    public String getDonationCompletedFlag() {
        return donationCompletedFlag;
    }

    public void setDonationCompletedFlag(String donationCompletedFlag) {
        this.donationCompletedFlag = donationCompletedFlag;
    }

    public double getVolumeCollectedMl() {
        return volumeCollectedMl;
    }

    public void setVolumeCollectedMl(double volumeCollectedMl) {
        this.volumeCollectedMl = volumeCollectedMl;
    }

    public String getRegistrationStatus() {
        return registrationStatus;
    }

    public void setRegistrationStatus(String registrationStatus) {
        this.registrationStatus = registrationStatus;
    }

    public String getImmediateReactionNotes() {
        return immediateReactionNotes;
    }

    public void setImmediateReactionNotes(String immediateReactionNotes) {
        this.immediateReactionNotes = immediateReactionNotes;
    }

    public String getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(String resultStatus) {
        this.resultStatus = resultStatus;
    }
}
