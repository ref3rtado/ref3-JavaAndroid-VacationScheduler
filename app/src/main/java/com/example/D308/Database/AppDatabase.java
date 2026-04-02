package com.example.D308.Database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.D308.Dao.ExcursionDao;
import com.example.D308.Dao.VacationDao;
import com.example.D308.Entities.Excursion;
import com.example.D308.Entities.Vacation;

@Database(entities = {Vacation.class, Excursion.class}, version = 8)
public abstract class AppDatabase extends RoomDatabase {

    public abstract VacationDao vacationDao();
    public abstract ExcursionDao excursionDao();
}
