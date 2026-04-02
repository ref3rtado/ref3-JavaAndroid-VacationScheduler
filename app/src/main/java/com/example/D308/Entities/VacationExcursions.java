package com.example.D308.Entities;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class VacationExcursions {
    @Embedded public Vacation vacation;
    @Relation(
            parentColumn = "vacation_id",
            entityColumn = "ex_vacation_id"
    )
    public List<Excursion> excursion_list;
}
