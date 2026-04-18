package com.raykay121.taginfo;

public class ModelMinister {

    public String members;
    String ministerPhotoLink, ministerName, ministerDesignation, ministerPlace;

    public ModelMinister(){
        // for firebase database
    }

    public ModelMinister(String ministerPhotoLink, String ministerName, String ministerDesignation,
                         String ministerPlace, String members) {
        this.ministerPhotoLink = ministerPhotoLink;
        this.ministerName = ministerName;
        this.ministerDesignation = ministerDesignation;
        this.ministerPlace = ministerPlace;
        this.members = members;

    }

    public String getMinisterPhotoLink() {
        return ministerPhotoLink;
    }

    public void setMinisterPhotoLink(String ministerPhotoLink) {
        this.ministerPhotoLink = ministerPhotoLink;
    }

    public String getMinisterName() {
        return ministerName;
    }

    public void setMinisterName(String ministerName) {
        this.ministerName = ministerName;
    }

    public String getMinisterDesignation() {
        return ministerDesignation;
    }

    public void setMinisterDesignation(String ministerDesignation) {
        this.ministerDesignation = ministerDesignation;
    }

    public String getMinisterPlace() {
        return ministerPlace;
    }

    public void setMinisterPlace(String ministerPlace) {
        this.ministerPlace = ministerPlace;
    }

    public String getMembers() {
        return members;
    }

    public void setMembers(String members) {
        this.members = members;
    }
}
