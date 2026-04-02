package com.example.D308.Entities;


import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Vacation {

    // Declare Fields
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "vacation_id")
    private Long mId;

    @NonNull
    @ColumnInfo(name = "vacation_name")
    private String mName;

    @NonNull
    @ColumnInfo(name = "accomodation")
    private String mAccommodation;

    @NonNull
    @ColumnInfo(name = "vacation_start")
    private String mStartDate;

    @NonNull
    @ColumnInfo(name = "vacation_end")
    private String mEndDate;

    @NonNull
    @ColumnInfo(name = "notifyOnStart")
    private Boolean mNotifyOnStart;





    //INIT

    public Vacation(@NonNull String name,
                    @NonNull String accommodation,
                    @NonNull String startDate,
                    @NonNull String endDate,
                    @NonNull Boolean notifyOnStart){
        mName = name;
        mAccommodation = accommodation;
        mStartDate = startDate;
        mEndDate = endDate;
        mNotifyOnStart = notifyOnStart;
    }

    // Getters

    @NonNull
    public Long getMId() {
        return mId;
    }

    @NonNull
    public String getMName() {
        return mName;
    }

    @NonNull
    public String getMAccommodation() {
        return mAccommodation;
    }

    @NonNull
    public String getMStartDate() {
        return mStartDate;
    }

    @NonNull
    public String getMEndDate() {
        return mEndDate;
    }

    @NonNull
    public Boolean getMNotifyOnStart() {
        return mNotifyOnStart;
    }

    //Setters
    public void setMId(Long mId) {
        this.mId = mId;
    }

    public void setMName(@NonNull String mName) {
        this.mName = mName;
    }

    public void setMAccommodation(@NonNull String mAccommodation) {
        this.mAccommodation = mAccommodation;
    }

    public void setMStartDate(@NonNull String mStartDate) {
        this.mStartDate = mStartDate;
    }

    public void setMEndDate(@NonNull String mEndDate) {
        this.mEndDate = mEndDate;
    }

    public void setMNotifyOnStart(@NonNull Boolean mNotifyOnStart) {
        this.mNotifyOnStart = mNotifyOnStart;
    }



}
