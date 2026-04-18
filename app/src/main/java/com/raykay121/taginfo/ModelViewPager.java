package com.raykay121.taginfo;

public class ModelViewPager {
    String headLine, headImage, details;

    public ModelViewPager(){
        //for firebase
    }

    public ModelViewPager(String headLine, String headImage, String details) {
        this.headLine = headLine;
        this.headImage = headImage;
        this.details = details;
    }


    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getHeadLine() {
        return headLine;
    }

    public void setHeadLine(String headLine) {
        this.headLine = headLine;
    }

    public String getHeadImage() {
        return headImage;
    }

    public void setHeadImage(String headImage) {
        this.headImage = headImage;
    }
}
