package com.raykay121.taginfo;

public class ModelInfo {



    String url, fatherName, motherName, spouse, birthday, birthPlace, seatPlace, eduLife, contact, workLife;


    public ModelInfo(){
        //for firebase

    }

    public ModelInfo(String url, String fatherName, String motherName, String spouse, String birthday, String birthPlace, String seatPlace, String eduLife, String contact, String workLife) {
        this.url = url;
        this.fatherName = fatherName;
        this.motherName = motherName;
        this.spouse = spouse;
        this.birthday = birthday;
        this.birthPlace = birthPlace;
        this.seatPlace = seatPlace;
        this.eduLife = eduLife;
        this.contact = contact;
        this.workLife = workLife;
    }


    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getSpouse() {
        return spouse;
    }

    public void setSpouse(String spouse) {
        this.spouse = spouse;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    public String getSeatPlace() {
        return seatPlace;
    }

    public void setSeatPlace(String seatPlace) {
        this.seatPlace = seatPlace;
    }

    public String getEduLife() {
        return eduLife;
    }

    public void setEduLife(String eduLife) {
        this.eduLife = eduLife;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getWorkLife() {
        return workLife;
    }

    public void setWorkLife(String workLife) {
        this.workLife = workLife;
    }
}
