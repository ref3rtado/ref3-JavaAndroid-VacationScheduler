package com.example.D308.Activities.MainActivity;

public class VacationListModel {
    public final String name, accommodation, startDate, endDate;
    public final Long id;
    public final Boolean doNotify;

    public VacationListModel(Long id,
                             String name,
                             String accommodation,
                             String startDate,
                             String endDate,
                             Boolean doNotify){
        this.id = id;
        this.name = name;
        this.accommodation = accommodation;
        this.startDate = startDate;
        this.endDate = endDate;
        this.doNotify = doNotify;
    }
}
