package com.controller;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "nurses")
public class Nurse {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nurse_id")
    private Long nurseId;
    
    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @Column(name = "gender")
    private String gender;
    
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    
    @Column(name = "mobile_number", unique = true)
    private String mobileNumber;
    
    @Column(name = "email_address", unique = true)
    private String emailAddress;
    
    @Column(name = "full_address")
    private String fullAddress;
    
    @Column(name = "government_id_upload")
    private String governmentIdUpload;
    
    @Column(name = "profile_photo_upload")
    private String profilePhotoUpload;
    
    @Column(name = "nursing_qualification")
    private String nursingQualification;
    
    @Column(name = "registration_number", unique = true)
    private String registrationNumber;
    
    @Column(name = "years_of_experience")
    private Integer yearsOfExperience;
    
    @Column(name = "specialized_skills")
    private String specializedSkills;
    
    @Column(name = "available_shift_types")
    private String availableShiftTypes;
    
    @Column(name = "preferred_areas")
    private String preferredAreas;
    
    @Column(name = "preferred_patient_gender")
    private String preferredPatientGender;
    
    @Column(name = "mtw_km")
    private Integer mtwKm;
    
    @Column(name = "latitude")
    private Double latitude;
    
    @Column(name = "longitude")
    private Double longitude;
    
    @Column(name = "pincode")
    private String pincode;
    
    @Column(name = "nursing_certificate")
    private String nursingCertificate;
    
    @Column(name = "registration_certificate")
    private String registrationCertificate;
    
    @Column(name = "account_holder_name")
    private String accountHolderName;
    
    @Column(name = "bank_name")
    private String bankName;
    
    @Column(name = "account_number")
    private String accountNumber;
    
    @Column(name = "upi_id")
    private String upiId;
    
    @Column(name = "ifsc_code")
    private String ifscCode;
    
    @Column(name = "agreement_consent")
    private Boolean agreementConsent = false;
    
    @Column(name = "active_status")
    private Boolean activeStatus = true;
    
    @Column(name = "created_at")
    private LocalDate createdAt = LocalDate.now();
    
    // Constructors
    public Nurse() {
    }
    
    public Nurse(Long nurseId, String fullName, String gender, LocalDate dateOfBirth, String mobileNumber, 
                String emailAddress, String fullAddress, String governmentIdUpload, String profilePhotoUpload,
                String nursingQualification, String registrationNumber, Integer yearsOfExperience, 
                String specializedSkills, String availableShiftTypes, String preferredAreas, 
                String preferredPatientGender, Integer mtwKm, Double latitude, Double longitude, 
                String pincode, String nursingCertificate, String registrationCertificate, 
                String accountHolderName, String bankName, String accountNumber, String upiId, 
                String ifscCode, Boolean agreementConsent, Boolean activeStatus, LocalDate createdAt) {
        this.nurseId = nurseId;
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.mobileNumber = mobileNumber;
        this.emailAddress = emailAddress;
        this.fullAddress = fullAddress;
        this.governmentIdUpload = governmentIdUpload;
        this.profilePhotoUpload = profilePhotoUpload;
        this.nursingQualification = nursingQualification;
        this.registrationNumber = registrationNumber;
        this.yearsOfExperience = yearsOfExperience;
        this.specializedSkills = specializedSkills;
        this.availableShiftTypes = availableShiftTypes;
        this.preferredAreas = preferredAreas;
        this.preferredPatientGender = preferredPatientGender;
        this.mtwKm = mtwKm;
        this.latitude = latitude;
        this.longitude = longitude;
        this.pincode = pincode;
        this.nursingCertificate = nursingCertificate;
        this.registrationCertificate = registrationCertificate;
        this.accountHolderName = accountHolderName;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.upiId = upiId;
        this.ifscCode = ifscCode;
        this.agreementConsent = agreementConsent;
        this.activeStatus = activeStatus;
        this.createdAt = createdAt;
    }

	public Long getNurseId() {
		return nurseId;
	}

	public void setNurseId(Long nurseId) {
		this.nurseId = nurseId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getFullAddress() {
		return fullAddress;
	}

	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}

	public String getGovernmentIdUpload() {
		return governmentIdUpload;
	}

	public void setGovernmentIdUpload(String governmentIdUpload) {
		this.governmentIdUpload = governmentIdUpload;
	}

	public String getProfilePhotoUpload() {
		return profilePhotoUpload;
	}

	public void setProfilePhotoUpload(String profilePhotoUpload) {
		this.profilePhotoUpload = profilePhotoUpload;
	}

	public String getNursingQualification() {
		return nursingQualification;
	}

	public void setNursingQualification(String nursingQualification) {
		this.nursingQualification = nursingQualification;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public Integer getYearsOfExperience() {
		return yearsOfExperience;
	}

	public void setYearsOfExperience(Integer yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}

	public String getSpecializedSkills() {
		return specializedSkills;
	}

	public void setSpecializedSkills(String specializedSkills) {
		this.specializedSkills = specializedSkills;
	}

	public String getAvailableShiftTypes() {
		return availableShiftTypes;
	}

	public void setAvailableShiftTypes(String availableShiftTypes) {
		this.availableShiftTypes = availableShiftTypes;
	}

	public String getPreferredAreas() {
		return preferredAreas;
	}

	public void setPreferredAreas(String preferredAreas) {
		this.preferredAreas = preferredAreas;
	}

	public String getPreferredPatientGender() {
		return preferredPatientGender;
	}

	public void setPreferredPatientGender(String preferredPatientGender) {
		this.preferredPatientGender = preferredPatientGender;
	}

	public Integer getMtwKm() {
		return mtwKm;
	}

	public void setMtwKm(Integer mtwKm) {
		this.mtwKm = mtwKm;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getNursingCertificate() {
		return nursingCertificate;
	}

	public void setNursingCertificate(String nursingCertificate) {
		this.nursingCertificate = nursingCertificate;
	}

	public String getRegistrationCertificate() {
		return registrationCertificate;
	}

	public void setRegistrationCertificate(String registrationCertificate) {
		this.registrationCertificate = registrationCertificate;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getUpiId() {
		return upiId;
	}

	public void setUpiId(String upiId) {
		this.upiId = upiId;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public Boolean getAgreementConsent() {
		return agreementConsent;
	}

	public void setAgreementConsent(Boolean agreementConsent) {
		this.agreementConsent = agreementConsent;
	}

	public Boolean getActiveStatus() {
		return activeStatus;
	}

	public void setActiveStatus(Boolean activeStatus) {
		this.activeStatus = activeStatus;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}
    
    
}