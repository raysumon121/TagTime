package com.raykay121.taginfo;

public class ModelTopRich {

    String aPosition, bName, cWorth, dAge, eSource, fSummary, gImage;

    public ModelTopRich(){
        //for firebase
    }


    public ModelTopRich(String aPosition, String bName, String cWorth, String dAge, String eSource, String fSummary, String gImage) {
        this.aPosition = aPosition;
        this.bName = bName;
        this.cWorth = cWorth;
        this.dAge = dAge;
        this.eSource = eSource;
        this.fSummary = fSummary;
        this.gImage = gImage;
    }

    public String getaPosition() {
        return aPosition;
    }

    public void setaPosition(String aPosition) {
        this.aPosition = aPosition;
    }

    public String getbName() {
        return bName;
    }

    public void setbName(String bName) {
        this.bName = bName;
    }

    public String getcWorth() {
        return cWorth;
    }

    public void setcWorth(String cWorth) {
        this.cWorth = cWorth;
    }

    public String getdAge() {
        return dAge;
    }

    public void setdAge(String dAge) {
        this.dAge = dAge;
    }

    public String geteSource() {
        return eSource;
    }

    public void seteSource(String eSource) {
        this.eSource = eSource;
    }

    public String getfSummary() {
        return fSummary;
    }

    public void setfSummary(String fSummary) {
        this.fSummary = fSummary;
    }

    public String getgImage() {
        return gImage;
    }

    public void setgImage(String gImage) {
        this.gImage = gImage;
    }
}
