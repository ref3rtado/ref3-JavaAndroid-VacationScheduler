package com.example.D308.Activities.DetailActivity;

import static com.example.D308.Relay.NotificationScheduler.cancelExcursionAlert;
import static com.example.D308.Relay.NotificationScheduler.cancelVacationAlert;

import android.content.Intent;
import android.database.sqlite.SQLiteConstraintException;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D308.Activities.AddEditActivities.AddExcursionActivity;
import com.example.D308.Activities.AddEditActivities.EditExcursionActivity;
import com.example.D308.Activities.AddEditActivities.EditVacationActivity;
import com.example.D308.Database.AppRepository;
import com.example.D308.Entities.Excursion;
import com.example.D308.Entities.VacationExcursions;
import com.example.D308.R;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import android.util.Log;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

public class VacationDetailsActivity extends AppCompatActivity implements ExcursionRowActions{

    public static final String EXTRA_VACATION_ID =
            "com.example.D308.Activities.DetailActivity.EXTRA_VACATION_ID";

    private AppRepository repo;

    private long vacationId;
    private RecyclerView recyclerView;
    private ExcursionViewAdapter adapter;
    private Button btnDeleteVacation;
    private ImageButton btnEditVacation;
    private Button btnAddExcursion;

    private TextView vacationNameText;
    private TextView accommodationText;
    private TextView startDateText;
    private TextView endDateText;

    private String vacationStartDate;
    private String vacationEndDate;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        final String TAG = "onCreate";

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        repo = AppRepository.getInstance(getApplicationContext());
        setContentView(R.layout.vacation_details);

        vacationNameText = findViewById(R.id.vd_vacation_title);
        accommodationText = findViewById(R.id.tvAccommodation);
        startDateText = findViewById(R.id.vd_start_date);
        endDateText = findViewById(R.id.vd_end_date);

        //IMPORTANT
        vacationId = (savedInstanceState == null) ?
                getIntent().getLongExtra(EXTRA_VACATION_ID, -1) :
                savedInstanceState.getLong(EXTRA_VACATION_ID);

        // In case there's an issue passing/retrieving the ID
        if(vacationId == -1){
            Toast.makeText(this,
                    "Error getting vacation details",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        repo.getVacationById(vacationId).observe(this, vacation -> {
            if (vacation == null) return;
            vacationNameText.setText(vacation.getMName());
            accommodationText.setText(vacation.getMAccommodation());
            //Need to assign global vars so I can pass them as Extras to excursion add/edit
            vacationStartDate = vacation.getMStartDate();
            vacationEndDate = vacation.getMEndDate();

            startDateText.setText(formatDate(vacationStartDate));
            endDateText.setText(formatDate(vacationEndDate));
        });

        // Excursion RecyclerView
        recyclerView = findViewById(R.id.rvExcursions);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ExcursionViewAdapter(new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        repo.getVacationExcursions(vacationId).observe(this, ve -> {
            if (ve == null || ve.excursion_list.isEmpty()){
                Log.d(TAG, "No Excursions found");
                adapter.setExcursions(java.util.Collections.emptyList());
                return;
            }
            Log.d(TAG, "Excursions exist, displaying excursions");
            List<ExcursionListModel> items = new ArrayList<>();
            for (Excursion exc : ve.excursion_list){
                items.add(new ExcursionListModel(
                        exc.getMId(),
                        exc.getMExcursionName(),
                        exc.getMExcursionDate(),
                        exc.getMNotifyOnDate()
                ));
            }
            adapter.setExcursions(items);
            //adapter.notifyDataSetChanged();
        });

        // Listeners
        btnEditVacation = findViewById(R.id.btnEditVacation);
        btnDeleteVacation = findViewById(R.id.btnDeleteVacation);
        btnAddExcursion = findViewById(R.id.btnAddExcursion);

        btnEditVacation.setOnClickListener(v -> onEditVacation());
        btnDeleteVacation.setOnClickListener(v -> onVacationDelete());
        btnAddExcursion.setOnClickListener(v -> onAddExcursion());


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.vacation_details), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    @Override
    protected void onResume(){
        //TODO: Need to repopulate with edits made
        super.onResume();
    }

    private String formatDate(String date){
        LocalDate tempDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        return tempDate.format(DateTimeFormatter.ofPattern("M/d/yyyy"));
    }
    private void onEditVacation(){
        final String TAG = "onEditVacation";
        Intent intent = new Intent(this, EditVacationActivity.class);
        intent.putExtra(EditVacationActivity.EXTRA_VACATION_ID, vacationId);
        Log.d(TAG, "Editing vacation with ID " + vacationId);
        startActivity(intent);
    }

    private void onVacationDelete(){
        final String TAG = "onVacationDelete";
        Log.d(TAG, "Deleting Vacation");
        if (adapter.getItemCount() > 0){
            Toast.makeText(this,
                            "Please remove excursions before deleting this vacation",
                            Toast.LENGTH_LONG).show();
            return;
        }
        else {
            cancelVacationAlert(
                    getApplicationContext(),
                    vacationNameText.getText().toString().trim(),
                    vacationId
            );
            repo.deleteVacationById(vacationId);
        }
        finish();
    }

    private void onAddExcursion(){
        Intent intent = new Intent(this, AddExcursionActivity.class);
        intent.putExtra(AddExcursionActivity.EXTRA_VACATION_ID, vacationId);
        intent.putExtra(AddExcursionActivity.EXTRA_VAC_STARTDATE, vacationStartDate);
        intent.putExtra(AddExcursionActivity.EXTRA_VAC_ENDDATE, vacationEndDate);
        startActivity(intent);
    }

    @Override
    public void onEditExcursion(@NonNull ExcursionListModel excursion){
        Intent intent = new Intent(this, EditExcursionActivity.class);
        intent.putExtra(EXTRA_VACATION_ID, vacationId);

        intent.putExtra(EditExcursionActivity.EXTRA_EXCURSION_ID, excursion.id);
        intent.putExtra(AddExcursionActivity.EXTRA_VAC_STARTDATE, vacationStartDate);
        intent.putExtra(AddExcursionActivity.EXTRA_VAC_ENDDATE, vacationEndDate);
        startActivity(intent);

    }

    @Override
    public void onDeleteExcursion(@NonNull ExcursionListModel excursion){
        final String TAG = "onDeleteExcursion";
        Log.d(TAG, "Deleting excursion..." + excursion.name);

        cancelExcursionAlert(
                getApplicationContext(),
                excursion.name,
                excursion.id
        );

        repo.deleteExcursionById(excursion.id);
    }
}
