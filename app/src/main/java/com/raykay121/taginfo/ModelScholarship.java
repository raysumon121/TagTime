package com.raykay121.taginfo;

public class ModelScholarship {
    String aScholarshipName, bUniversityName, cDepartment, dCourse, eStipend, fAwardNumber, gEligibility, hLastDate;

    public ModelScholarship(){
        //for firebase
    }
    public ModelScholarship(String aScholarshipName, String bUniversityName, String cDepartment, String dCourse, String eStipend, String fAwardNumber, String gEligibility, String hLastDate) {
        this.aScholarshipName = aScholarshipName;
        this.bUniversityName = bUniversityName;
        this.cDepartment = cDepartment;
        this.dCourse = dCourse;
        this.eStipend = eStipend;
        this.fAwardNumber = fAwardNumber;
        this.gEligibility = gEligibility;
        this.hLastDate = hLastDate;
    }

    public String getaScholarshipName() {
        return aScholarshipName;
    }

    public void setaScholarshipName(String aScholarshipName) {
        this.aScholarshipName = aScholarshipName;
    }

    public String getbUniversityName() {
        return bUniversityName;
    }

    public void setbUniversityName(String bUniversityName) {
        this.bUniversityName = bUniversityName;
    }

    public String getcDepartment() {
        return cDepartment;
    }

    public void setcDepartment(String cDepartment) {
        this.cDepartment = cDepartment;
    }

    public String getdCourse() {
        return dCourse;
    }

    public void setdCourse(String dCourse) {
        this.dCourse = dCourse;
    }

    public String geteStipend() {
        return eStipend;
    }

    public void seteStipend(String eStipend) {
        this.eStipend = eStipend;
    }

    public String getfAwardNumber() {
        return fAwardNumber;
    }

    public void setfAwardNumber(String fAwardNumber) {
        this.fAwardNumber = fAwardNumber;
    }

    public String getgEligibility() {
        return gEligibility;
    }

    public void setgEligibility(String gEligibility) {
        this.gEligibility = gEligibility;
    }

    public String gethLastDate() {
        return hLastDate;
    }

    public void sethLastDate(String hLastDate) {
        this.hLastDate = hLastDate;
    }
}
