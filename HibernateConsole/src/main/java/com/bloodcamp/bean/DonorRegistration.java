package com.bloodcamp.bean;

import java.sql.Date;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DONOR_REG_TBL")
public class DonorRegistration {

    @Id
    @Column(name = "REGISTRATION_ID")
    private String registrationID;

    @Column(name = "CAMP_DATE")
    private Date campDate;

    @Column(name = "DONOR_NAME")
    private String donorName;

    @Column(name = "AGE_YEARS")
    private int ageYears;

    @Column(name = "GENDER")
    private String gender;

    @Column(name = "CONTACT_MOBILE")
    private String contactMobile;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "BLOOD_GROUP")
    private String bloodGroup;

    @Column(name = "RECENT_ILLNESS")
    private String selfDeclRecentIllness;

    @Column(name = "MEDICATION")
    private String selfDeclMedication;

    @Column(name = "PREFERRED_ARRIVAL_SLOT")
    private String preferredArrivalSlot;

    @Column(name = "REGISTRATION_STATUS")
    private String registrationStatus;

    @Column(name = "CREATED_TIMESTAMP")
    private Timestamp createdTimestamp;

    @Column(name = "CANCELLATION_REASON")
    private String cancellationReason;

    // Getters and Setters

    public String getRegistrationID() {
        return registrationID;
    }

    public void setRegistrationID(String registrationID) {
        this.registrationID = registrationID;
    }

    public Date getCampDate() {
        return campDate;
    }

    public void setCampDate(Date campDate) {
        this.campDate = campDate;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public int getAgeYears() {
        return ageYears;
    }

    public void setAgeYears(int ageYears) {
        this.ageYears = ageYears;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getContactMobile() {
        return contactMobile;
    }

    public void setContactMobile(String contactMobile) {
        this.contactMobile = contactMobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getSelfDeclRecentIllness() {
        return selfDeclRecentIllness;
    }

    public void setSelfDeclRecentIllness(String selfDeclRecentIllness) {
        this.selfDeclRecentIllness = selfDeclRecentIllness;
    }

    public String getSelfDeclMedication() {
        return selfDeclMedication;
    }

    public void setSelfDeclMedication(String selfDeclMedication) {
        this.selfDeclMedication = selfDeclMedication;
    }

    public String getPreferredArrivalSlot() {
        return preferredArrivalSlot;
    }

    public void setPreferredArrivalSlot(String preferredArrivalSlot) {
        this.preferredArrivalSlot = preferredArrivalSlot;
    }

    public String getRegistrationStatus() {
        return registrationStatus;
    }

    public void setRegistrationStatus(String registrationStatus) {
        this.registrationStatus = registrationStatus;
    }

    public Timestamp getCreatedTimestamp() {
        return createdTimestamp;
    }

    public void setCreatedTimestamp(Timestamp createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }
}
