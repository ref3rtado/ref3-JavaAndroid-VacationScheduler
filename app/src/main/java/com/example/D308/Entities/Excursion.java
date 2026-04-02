package com.example.D308.Entities;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "Excursion",
        foreignKeys = @ForeignKey(
            entity = Vacation.class,
            parentColumns = "vacation_id",
            childColumns = "ex_vacation_id",
            onDelete = ForeignKey.RESTRICT
        )
)
public class Excursion {

    //Fields

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "excursion_id")
    private Long mId;

    //TODO: Set up foreign key constraints to prevent deletion of vacation with excursions
    @NonNull
    @ColumnInfo(name = "ex_vacation_id")
    private Long mVacationId;

    @NonNull
    @ColumnInfo(name = "excursion_name")
    private String mExcursionName;

    @NonNull
    @ColumnInfo(name = "excursion_date")
    private String mExcursionDate;

    @NonNull
    @ColumnInfo(name = "notifyOnDate")
    private Boolean mNotifyOnDate;

    // INIT
    public Excursion(@NonNull Long vacationId,
                     @NonNull String excursionName,
                     @NonNull String excursionDate,
                     @NonNull Boolean notifyOnDate){
        mVacationId = vacationId;
        mExcursionName = excursionName;
        mExcursionDate = excursionDate;
        mNotifyOnDate = notifyOnDate;
    }

    // Getters Setters
    public Long getMId() {
        return mId;
    }

    public void setMId(Long mId) {
        this.mId = mId;
    }

    @NonNull
    public Long getMVacationId() {
        return mVacationId;
    }

    public void setMVacationId(@NonNull Long mVacationId) {
        this.mVacationId = mVacationId;
    }

    @NonNull
    public String getMExcursionName() {
        return mExcursionName;
    }

    public void setMExcursionName(@NonNull String mExcursionName) {
        this.mExcursionName = mExcursionName;
    }

    @NonNull
    public String getMExcursionDate() {
        return mExcursionDate;
    }

    public void setMExcursionDate(@NonNull String mExcursionDate) {
        this.mExcursionDate = mExcursionDate;
    }

    @NonNull
    public Boolean getMNotifyOnDate(){
        return mNotifyOnDate;
    }
    public void setMNotifyOnDate(Boolean val){
        this.mNotifyOnDate = val;
    }

}
