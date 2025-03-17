package com.btw.fe.additional.model;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Additional {

    @Id
    private Long rownumber;
    private String company;
    private String invoicenum;
    private String patientfamilyname1;
    private String patientfamilyname2;
    private String patientfirstname;
    private String patientfirstname2;
    private String idpatient;
    private String tipodocpatient;
    private String patientaddress;
    private String patientcity;
    private String patientcitynum;
    private String idpatientcountry;
    private String idpatientcountrycode;
    private String patientcountry;
    private String serviceprovidercode;
    private String patientpaymentmode;
    private String patientcoverage;
    private String contractnumber;
    private String policynumber;
    private String sharedpaymentamt;
    private String copaymentamt;
    private String moderatingfeeamt;

    public Long getRownumber() {
        return rownumber;
    }

    public void setRownumber(Long rownumber) {
        this.rownumber = rownumber;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getInvoicenum() {
        return invoicenum;
    }

    public void setInvoicenum(String invoicenum) {
        this.invoicenum = invoicenum;
    }

    public String getPatientfamilyname1() {
        return patientfamilyname1;
    }

    public void setPatientfamilyname1(String patientfamilyname1) {
        this.patientfamilyname1 = patientfamilyname1;
    }

    public String getPatientfamilyname2() {
        return patientfamilyname2;
    }

    public void setPatientfamilyname2(String patientfamilyname2) {
        this.patientfamilyname2 = patientfamilyname2;
    }

    public String getPatientfirstname() {
        return patientfirstname;
    }

    public void setPatientfirstname(String patientfirstname) {
        this.patientfirstname = patientfirstname;
    }

    public String getPatientfirstname2() {
        return patientfirstname2;
    }

    public void setPatientfirstname2(String patientfirstname2) {
        this.patientfirstname2 = patientfirstname2;
    }

    public String getIdpatient() {
        return idpatient;
    }

    public void setIdpatient(String idpatient) {
        this.idpatient = idpatient;
    }

    public String getTipodocpatient() {
        return tipodocpatient;
    }

    public void setTipodocpatient(String tipodocpatient) {
        this.tipodocpatient = tipodocpatient;
    }

    public String getPatientaddress() {
        return patientaddress;
    }

    public void setPatientaddress(String patientaddress) {
        this.patientaddress = patientaddress;
    }

    public String getPatientcity() {
        return patientcity;
    }

    public void setPatientcity(String patientcity) {
        this.patientcity = patientcity;
    }

    public String getPatientcitynum() {
        return patientcitynum;
    }

    public void setPatientcitynum(String patientcitynum) {
        this.patientcitynum = patientcitynum;
    }

    public String getIdpatientcountry() {
        return idpatientcountry;
    }

    public void setIdpatientcountry(String idpatientcountry) {
        this.idpatientcountry = idpatientcountry;
    }

    public String getIdpatientcountrycode() {
        return idpatientcountrycode;
    }

    public void setIdpatientcountrycode(String idpatientcountrycode) {
        this.idpatientcountrycode = idpatientcountrycode;
    }

    public String getPatientcountry() {
        return patientcountry;
    }

    public void setPatientcountry(String patientcountry) {
        this.patientcountry = patientcountry;
    }

    public String getServiceprovidercode() {
        return serviceprovidercode;
    }

    public void setServiceprovidercode(String serviceprovidercode) {
        this.serviceprovidercode = serviceprovidercode;
    }

    public String getPatientpaymentmode() {
        return patientpaymentmode;
    }

    public void setPatientpaymentmode(String patientpaymentmode) {
        this.patientpaymentmode = patientpaymentmode;
    }

    public String getPatientcoverage() {
        return patientcoverage;
    }

    public void setPatientcoverage(String patientcoverage) {
        this.patientcoverage = patientcoverage;
    }

    public String getContractnumber() {
        return contractnumber;
    }

    public void setContractnumber(String contractnumber) {
        this.contractnumber = contractnumber;
    }

    public String getPolicynumber() {
        return policynumber;
    }

    public void setPolicynumber(String policynumber) {
        this.policynumber = policynumber;
    }

    public String getSharedpaymentamt() {
        return sharedpaymentamt;
    }

    public void setSharedpaymentamt(String sharedpaymentamt) {
        this.sharedpaymentamt = sharedpaymentamt;
    }

    public String getCopaymentamt() {
        return copaymentamt;
    }

    public void setCopaymentamt(String copaymentamt) {
        this.copaymentamt = copaymentamt;
    }

    public String getModeratingfeeamt() {
        return moderatingfeeamt;
    }

    public void setModeratingfeeamt(String moderatingfeeamt) {
        this.moderatingfeeamt = moderatingfeeamt;
    }
}
