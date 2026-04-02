package com.example.D308.Dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.D308.Entities.Excursion;

@Dao
public interface ExcursionDao {

    @Query("SELECT * FROM Excursion WHERE excursion_id = :id")
    LiveData<Excursion> getExcursionById(long id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long addExcursion(Excursion excursion);

    @Update
    void updateExcursion(Excursion excursion);

    @Delete
    void deleteExcursion(Excursion excursion);

    @Query("DELETE FROM Excursion WHERE excursion_id = :id")
    void deleteExcursionById(long id);

}
