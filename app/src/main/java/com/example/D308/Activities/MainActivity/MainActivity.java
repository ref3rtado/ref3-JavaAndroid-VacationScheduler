package com.example.D308.Activities.MainActivity;

import android.content.Intent;
import android.database.Observable;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D308.Activities.AddEditActivities.AddVacationActivity;
import com.example.D308.Activities.DetailActivity.VacationDetailsActivity;
import com.example.D308.Database.AppRepository;
import com.example.D308.Entities.Vacation;
import com.example.D308.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements VacationRowActions {

    private RecyclerView recyclerView;
    private VacationViewAdapter adapter;
    private Button addVacationButton;

    private AppRepository repo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        final String TAG = "onCreate: MainActivity";

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        repo = AppRepository.getInstance(getApplicationContext());

        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.vacation_list_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new VacationViewAdapter(new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);

        Log.d(TAG, "About to call getVacations");

        repo.getVacations().observe(this, vacations -> {

            if (vacations == null) {
                Log.d(TAG, "vacations == null");
                vacations = java.util.Collections.emptyList();
            }
            Log.d(TAG, "About to create new ArrayList");
            List<VacationListModel> items = new ArrayList<>();
            for (Vacation vac : vacations){
                items.add(new VacationListModel(
                    vac.getMId(),
                    vac.getMName(),
                    vac.getMAccommodation(),
                    vac.getMStartDate(),
                    vac.getMEndDate(),
                    vac.getMNotifyOnStart()
                    ));
                }
            adapter.setVacations(items);
            //adapter.notifyDataSetChanged();
        });



        addVacationButton = findViewById(R.id.add_vacation_button);
        addVacationButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddVacationActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    public void onRowClicked(@NonNull VacationListModel vacation){
        onViewDetails(vacation);
    }

    @Override
    public void onViewDetails(@NonNull VacationListModel vacation){
        Intent intent = new Intent(this, VacationDetailsActivity.class);
        intent.putExtra(VacationDetailsActivity.EXTRA_VACATION_ID, vacation.id);
        startActivity(intent);

    }

    public void onShare(@NonNull VacationListModel vacation){
        String subject = "Upcoming vacation";
        String body =
                vacation.name + "\n"
                + "Accommodation: " + vacation.accommodation + "\n"
                + "Start Date: " + vacation.startDate + "\n"
                + "End Date: " + vacation.endDate + "\n";

        Intent msgIntent = new Intent(Intent.ACTION_SEND).setType("text/plain");
        msgIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        msgIntent.putExtra(Intent.EXTRA_TEXT, body);

        Intent sendMethod = Intent.createChooser(msgIntent, "Share vacation");
        startActivity(sendMethod);

    }
}