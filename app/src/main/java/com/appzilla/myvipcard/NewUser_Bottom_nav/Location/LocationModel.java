package com.appzilla.myvipcard.NewUser_Bottom_nav.Location;

public class LocationModel {

    String text_locationOne;
    String text_locationTwo;

    String text_locationThree;
    Integer AuthorImage;


    public LocationModel(String text_locationOne, String text_locationTwo, String text_locationThree, Integer authorImage) {
        this.text_locationOne = text_locationOne;
        this.text_locationTwo = text_locationTwo;
        this.text_locationThree = text_locationThree;
        AuthorImage = authorImage;
    }

    public LocationModel() {
    }

    public String getText_locationOne() {
        return text_locationOne;
    }

    public void setText_locationOne(String text_locationOne) {
        this.text_locationOne = text_locationOne;
    }

    public String getText_locationTwo() {
        return text_locationTwo;
    }

    public void setText_locationTwo(String text_locationTwo) {
        this.text_locationTwo = text_locationTwo;
    }

    public Integer getAuthorImage() {
        return AuthorImage;
    }

    public void setAuthorImage(Integer authorImage) {
        AuthorImage = authorImage;
    }

    public String getText_locationThree() {
        return text_locationThree;
    }

    public void setText_locationThree(String text_locationThree) {
        this.text_locationThree = text_locationThree;
    }
}
