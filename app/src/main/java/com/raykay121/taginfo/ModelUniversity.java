package com.raykay121.taginfo;

public class ModelUniversity {
    String uniType;


    public ModelUniversity(){
        //for firebase
    }

    public ModelUniversity(String uniType) {
        this.uniType = uniType;
    }

    public String getUniType() {
        return uniType;
    }

    public void setUniType(String uniType) {
        this.uniType = uniType;
    }
}
