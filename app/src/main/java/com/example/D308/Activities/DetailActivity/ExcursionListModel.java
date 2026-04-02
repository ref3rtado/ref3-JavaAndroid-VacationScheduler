package com.example.D308.Activities.DetailActivity;

public class ExcursionListModel {
    public final String name;
    public final String date;
    public final Long id;
    public final Boolean doNotify;

    public ExcursionListModel(Long id, String name, String date, Boolean doNotify){
        this.id = id;
        this.name = name;
        this.date = date;
        this.doNotify = doNotify;
    }
}
