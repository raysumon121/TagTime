package com.raykay121.taginfo;

public class ModelTopPerson {
    String aPosition, bName, cImage, dDesignation, eSummary;


    public ModelTopPerson(){
        //for firebase
    }



    public ModelTopPerson(String aPosition, String bName, String cImage, String dDesignation, String eSummary) {
        this.aPosition = aPosition;
        this.bName = bName;
        this.cImage = cImage;
        this.dDesignation = dDesignation;
        this.eSummary = eSummary;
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

    public String getcImage() {
        return cImage;
    }

    public void setcImage(String cImage) {
        this.cImage = cImage;
    }

    public String getdDesignation() {
        return dDesignation;
    }

    public void setdDesignation(String dDesignation) {
        this.dDesignation = dDesignation;
    }

    public String geteSummary() {
        return eSummary;
    }

    public void seteSummary(String eSummary) {
        this.eSummary = eSummary;
    }
}
