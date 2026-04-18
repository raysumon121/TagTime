package com.raykay121.taginfo;

public class ModelTopRV {

    String topImage, topCat;

    public ModelTopRV(){
        //for firebase
    }

    public ModelTopRV(String topImage, String topCat) {
        this.topImage = topImage;
        this.topCat = topCat;
    }


    public String getTopImage() {
        return topImage;
    }

    public void setTopImage(String topImage) {
        this.topImage = topImage;
    }

    public String getTopCat() {
        return topCat;
    }

    public void setTopCat(String topCat) {
        this.topCat = topCat;
    }
}
