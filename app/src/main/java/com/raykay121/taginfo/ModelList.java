package com.raykay121.taginfo;

public class ModelList {

    String catName;
    String catIconLink;
    String members;


    public ModelList() {

    }

    public ModelList(String catName, String catIconLink, String members) {
        this.catName = catName;
        this.catIconLink = catIconLink;
        this.members = members;
    }


    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getCatIconLink() {
        return catIconLink;
    }

    public void setCatIconLink(String catIconLink) {
        this.catIconLink = catIconLink;
    }

    public String getMembers() {
        return members;
    }

    public void setMembers(String members) {
        this.members = members;
    }
}
