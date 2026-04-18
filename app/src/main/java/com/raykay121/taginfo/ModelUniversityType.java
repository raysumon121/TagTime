package com.raykay121.taginfo;

public class ModelUniversityType {
    String logoUrl, uName, cRank, wRank, admissionInfo;


    public ModelUniversityType(){
        //for firebase
    }
    public ModelUniversityType(String logoUrl, String uName, String cRank, String wRank, String admissionInfo) {
        this.logoUrl = logoUrl;
        this.uName = uName;
        this.cRank = cRank;
        this.wRank = wRank;
        this.admissionInfo = admissionInfo;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getcRank() {
        return cRank;
    }

    public void setcRank(String cRank) {
        this.cRank = cRank;
    }

    public String getwRank() {
        return wRank;
    }

    public void setwRank(String wRank) {
        this.wRank = wRank;
    }

    public String getAdmissionInfo() {
        return admissionInfo;
    }

    public void setAdmissionInfo(String admissionInfo) {
        this.admissionInfo = admissionInfo;
    }
}
