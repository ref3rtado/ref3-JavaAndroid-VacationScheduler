package com.example.D308.Dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.D308.Entities.Vacation;
import com.example.D308.Entities.VacationExcursions;

import java.util.List;

@Dao
public interface VacationDao {
    @Query("SELECT * FROM Vacation WHERE vacation_id = :id")
    LiveData<Vacation> getVacationById(long id);

    //TODO: Make a helper method to convert F.End MM-DD-YYYY to YYYY-MM-DD for B.End
    @Query("SELECT * FROM Vacation ORDER BY vacation_start ASC")
    LiveData<List<Vacation>> getVacations();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long addVacation(Vacation vacation);

    @Update
    void updateVacation(Vacation vacation);

    @Delete
    void deleteVacation(Vacation vacation);

    @Query("DELETE FROM Vacation WHERE vacation_id = :id")
    void deleteVacationById(long id);

    // One-to-Many relationship
    @Transaction
    @Query("SELECT * FROM Vacation WHERE vacation_id = :id")
    LiveData<VacationExcursions> getVacationExcursions(long id);
}
