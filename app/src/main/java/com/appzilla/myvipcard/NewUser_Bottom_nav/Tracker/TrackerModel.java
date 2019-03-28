package com.appzilla.myvipcard.NewUser_Bottom_nav.Tracker;

public class TrackerModel {

    private String date_text,location_text,spent_text,saved_text;

    public TrackerModel() {
    }

    public TrackerModel(String date_text, String location_text, String spent_text, String saved_text) {
        this.date_text = date_text;
        this.location_text = location_text;
        this.spent_text = spent_text;
        this.saved_text = saved_text;
    }


    public String getDate_text() {
        return date_text;
    }

    public void setDate_text(String date_text) {
        this.date_text = date_text;
    }

    public String getLocation_text() {
        return location_text;
    }

    public void setLocation_text(String location_text) {
        this.location_text = location_text;
    }

    public String getSpent_text() {
        return spent_text;
    }

    public void setSpent_text(String spent_text) {
        this.spent_text = spent_text;
    }

    public String getSaved_text() {
        return saved_text;
    }

    public void setSaved_text(String saved_text) {
        this.saved_text = saved_text;
    }
}
