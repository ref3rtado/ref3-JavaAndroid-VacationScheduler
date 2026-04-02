package com.example.D308.Activities.AddEditActivities;


import static com.example.D308.Relay.NotificationScheduler.scheduleVacationAlert;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.D308.Database.AppRepository;
import com.example.D308.Entities.Vacation;
import com.example.D308.R;
import com.google.android.material.materialswitch.MaterialSwitch;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class AddVacationActivity extends AppCompatActivity {


    private EditText aevTitle;
    private EditText aevAccommodation;
    private EditText aevStartDate;
    private EditText aevEndDate;
    private Button cancelButton, saveButton;

    private String startDate;
    private String endDate;

    private Boolean validStartDate, validEndDate;
    private MaterialSwitch notifySwitch;



    private AppRepository repo;


    protected void onCreate(Bundle savedInstanceState){
        final String TAG = "AddVacation onCreate";
        super.onCreate(savedInstanceState);

        repo = AppRepository.getInstance(getApplicationContext());

        setContentView(R.layout.add_edit_vacation);

        aevTitle = findViewById(R.id.aevTitle);
        aevAccommodation = findViewById(R.id.aevAccommodation);

        notifySwitch = findViewById(R.id.switchNotifyMe);

        aevStartDate = findViewById(R.id.aevStartDate);
        aevEndDate = findViewById(R.id.aevEndDate);
        cancelButton = findViewById(R.id.btnCancel);
        saveButton = findViewById(R.id.btnSaveVacation);

        aevStartDate.setOnClickListener(v -> {
            showDatePicker(aevStartDate);
        });

        aevEndDate.setOnClickListener(v -> showDatePicker(aevEndDate));

        //TODO: Implement onSave method
        saveButton.setOnClickListener(v -> {
            if(!vacationValid()){
                return;
            }
            onSave();
        });
        cancelButton.setOnClickListener(v-> finish());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_edit_vacation), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void showDatePicker(EditText dateField){
        final String TAG = "ShowDatePicker";

        Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePicker = new DatePickerDialog(
                this,
                (view, y, m, d) -> {
                    m++;
                    String datePicked = m + "/" + d + "/" + y;
                    dateField.setText(datePicked);
                    String tmpDate = formattedDate(datePicked);

                    if (dateField == aevStartDate) {
                        if (isValidStartDate(tmpDate)){
                            startDate = tmpDate;
                            aevStartDate.setError(null);
                            validStartDate = true;
                        } else {
                            aevStartDate.setError("Invalid Date Range");
                            validStartDate = false;
                        }
                    } else if (dateField == aevEndDate) {
                        if (isValidEndDate(tmpDate)) {
                            endDate = tmpDate;
                            aevEndDate.setError(null);
                            validEndDate = true;
                        } else {
                            aevEndDate.setError("Invalid Date Range");
                            validEndDate = false;
                        }
                    }
                }, year, month, day
        );
        datePicker.show();
    }

    private String formattedDate(String date){
        LocalDate tempDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("M/d/yyyy"));
        return tempDate.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    }
    private Boolean isValidStartDate(String newDate) {
        final String TAG = "Checking isValidDate";
        if (endDate == null) {
            return true;
        }
        if (newDate.compareTo(endDate) <= 0) {
            return true;
        }
        return false;
    }
    private Boolean isValidEndDate(String newDate) {
        final String TAG = "Checking isValidDate";
        if (startDate == null) {
            return true;
        }
        if (newDate.compareTo(startDate) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    protected void onResume(){
        super.onResume();
    }

    @Override
    protected void onDestroy(){
        final String TAG = "AddVacationActivity onDestroy";
        Log.d(TAG, "Touching onDestroy method");
        super.onDestroy();

        // May not need this method.
    }
    private void onSave(){
        final String TAG = "onSave";
        Boolean doNotify = notifySwitch.isChecked();


        Log.d(TAG, "Saving NEW vacation with values:");
        Log.d(TAG, "Title: " + aevTitle.getText());
        Log.d(TAG, "Accommodation: " + aevAccommodation.getText());
        Log.d(TAG, "Start Date: " + startDate);
        Log.d(TAG, "Start Date: " + endDate);
        Log.d(TAG, "Notify? " + notifySwitch.isChecked());

        Vacation newVacation = new Vacation(
                aevTitle.getText().toString().trim(),
                aevAccommodation.getText().toString().trim(),
                startDate,
                endDate,
                doNotify
        );


        repo.addVacation(newVacation, id -> {
            if(notifySwitch.isChecked()){
                scheduleVacationAlert(
                        getApplicationContext(),
                        newVacation.getMName(),
                        id,
                        startDate,
                        endDate
                );
            }
        });

        finish();
    }

    private Boolean vacationValid(){
        if(!validStartDate || !validEndDate){
            Toast.makeText(this, "Invalid date range", Toast.LENGTH_SHORT).show();
            return false;
        }
        if(aevTitle == null || aevTitle.getText().length() == 0){
            Toast.makeText(this,
                    "Please enter a vacation name",
                    Toast.LENGTH_SHORT).show();
            return false;
        }
        if(aevAccommodation == null || aevAccommodation.getText().length() == 0){
            Toast.makeText(this,
                    "Please enter accommodation",
                    Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }


}

