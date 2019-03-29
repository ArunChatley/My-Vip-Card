package com.appzilla.myvipcard.NewUser_Bottom_nav.UserProfile;

public class UserProfileModel {

    private String textDate,textAmount;


    public UserProfileModel() {
    }

    public UserProfileModel(String textDate, String textAmount) {
        this.textDate = textDate;
        this.textAmount = textAmount;
    }


    public String getTextDate() {
        return textDate;
    }

    public void setTextDate(String textDate) {
        this.textDate = textDate;
    }

    public String getTextAmount() {
        return textAmount;
    }

    public void setTextAmount(String textAmount) {
        this.textAmount = textAmount;
    }
}
