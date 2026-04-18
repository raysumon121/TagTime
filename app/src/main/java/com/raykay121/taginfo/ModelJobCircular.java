package com.raykay121.taginfo;

public class ModelJobCircular {
    String aMinistry, bPost, cGrade, dSalary, eQualifications, fExperience, gComment, hLastDate;

    public ModelJobCircular(){
        //for firebase
    }


    public ModelJobCircular(String aMinistry, String bPost, String cGrade, String dSalary, String eQualifications, String fExperience, String gComment, String hLastDate) {
        this.aMinistry = aMinistry;
        this.bPost = bPost;
        this.cGrade = cGrade;
        this.dSalary = dSalary;
        this.eQualifications = eQualifications;
        this.fExperience = fExperience;
        this.gComment = gComment;
        this.hLastDate = hLastDate;
    }

    public String getaMinistry() {
        return aMinistry;
    }

    public void setaMinistry(String aMinistry) {
        this.aMinistry = aMinistry;
    }

    public String getbPost() {
        return bPost;
    }

    public void setbPost(String bPost) {
        this.bPost = bPost;
    }

    public String getcGrade() {
        return cGrade;
    }

    public void setcGrade(String cGrade) {
        this.cGrade = cGrade;
    }

    public String getdSalary() {
        return dSalary;
    }

    public void setdSalary(String dSalary) {
        this.dSalary = dSalary;
    }

    public String geteQualifications() {
        return eQualifications;
    }

    public void seteQualifications(String eQualifications) {
        this.eQualifications = eQualifications;
    }

    public String getfExperience() {
        return fExperience;
    }

    public void setfExperience(String fExperience) {
        this.fExperience = fExperience;
    }

    public String getgComment() {
        return gComment;
    }

    public void setgComment(String gComment) {
        this.gComment = gComment;
    }

    public String gethLastDate() {
        return hLastDate;
    }

    public void sethLastDate(String hLastDate) {
        this.hLastDate = hLastDate;
    }
}
