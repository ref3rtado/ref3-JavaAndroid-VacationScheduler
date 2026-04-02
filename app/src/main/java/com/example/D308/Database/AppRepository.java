package com.example.D308.Database;

import android.content.Context;

import androidx.lifecycle.LiveData;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.D308.Dao.ExcursionDao;
import com.example.D308.Dao.VacationDao;
import com.example.D308.Entities.Excursion;
import com.example.D308.Entities.Vacation;
import com.example.D308.Entities.VacationExcursions;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class AppRepository {

    //NOTE: WRITES = RUN EXECUTOR SERVICES ON THIS CLASS
    //
    private static AppRepository mAppRepo;

    private static final int MAX_THREADS= 4;
    private static final ExecutorService mDbExecutor = Executors.newFixedThreadPool(MAX_THREADS);

    private final ExcursionDao mExcursionDao;
    private final VacationDao mVacationDao;
    private final LiveData<List<Vacation>> allVacations;


    public static AppRepository getInstance(Context context){
        if (mAppRepo == null){
            mAppRepo = new AppRepository(context.getApplicationContext());
        }
        return mAppRepo;
    }

    private AppRepository(Context context){
        AppDatabase db = Room.databaseBuilder(context, AppDatabase.class, "app.db")
                .fallbackToDestructiveMigration(true)
                .build();

        mVacationDao = db.vacationDao();
        mExcursionDao = db.excursionDao();
        allVacations = mVacationDao.getVacations();

        //TODO: ? Initialize data for tests, set up tests ?
    }

    //VACATION METHODS

    public LiveData<List<Vacation>> getVacations(){
        return allVacations;
    }

    public LiveData<Vacation> getVacationById(long id) {
        return mVacationDao.getVacationById(id);
    }
    public void addVacation(Vacation vacation, Consumer<Long> onInserted){
        mDbExecutor.execute(() -> {
            long id = mVacationDao.addVacation(vacation);
            if (onInserted != null) onInserted.accept(id);
        });
    }

    public void updateVacation(Vacation vacation){
        mDbExecutor.execute(() -> mVacationDao.updateVacation(vacation));
    }

    public void deleteVacation(Vacation vacation){
        mDbExecutor.execute(() -> mVacationDao.deleteVacation(vacation));
    }

    public void deleteVacationById(long id){
        mDbExecutor.execute(() -> mVacationDao.deleteVacationById(id));
    }

    // Excursion x Vacation methods
    public LiveData<VacationExcursions> getVacationExcursions(long id){
        return mVacationDao.getVacationExcursions(id);
    }

    // Excursion methods
    public void addExcursion(Excursion excursion, Consumer<Long> onInserted){
        mDbExecutor.execute(() -> {
            long id = mExcursionDao.addExcursion(excursion);
            if (onInserted != null) onInserted.accept(id);
        });
    }
    public void deleteExcursionById(long id){
        mDbExecutor.execute(() -> mExcursionDao.deleteExcursionById(id));
    }
    public LiveData<Excursion> getExcursionById(long id){
        return mExcursionDao.getExcursionById(id);
    }
    public void updateExcursion(Excursion excursion){
        mDbExecutor.execute(() -> mExcursionDao.updateExcursion(excursion));
    }
}
