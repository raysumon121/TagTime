package com.raykay121.taginfo;

public class ModelNews {
    String headline, imageUrl;

    public ModelNews(String headline, String imageUrl) {
        this.headline = headline;
        this.imageUrl = imageUrl;
    }

    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
