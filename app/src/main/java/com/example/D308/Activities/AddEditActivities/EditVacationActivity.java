package com.example.D308.Activities.AddEditActivities;

import static com.example.D308.Relay.NotificationScheduler.cancelVacationAlert;
import static com.example.D308.Relay.NotificationScheduler.scheduleVacationAlert;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.D308.Database.AppRepository;
import com.example.D308.Entities.Vacation;
import com.example.D308.R;
import com.example.D308.Relay.AlertEntity;
import com.google.android.material.materialswitch.MaterialSwitch;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

public class EditVacationActivity extends AppCompatActivity {
    public static final String EXTRA_VACATION_ID =
            "com.example.D308.Activities.AddEditActivities.EXTRA_VACATION_ID";

    private AppRepository repo;
    private EditText aevTitle, aevAccommodation, aevStartDate, aevEndDate;
    private String startDate, endDate;
    private Boolean validStartDate, validEndDate;
    private MaterialSwitch notifySwitch;
    private Vacation vacation;

    protected void onCreate(Bundle savedInstanceState){
        final String TAG = "Edit Vacation OnCreate";

        super.onCreate(savedInstanceState);
        repo = AppRepository.getInstance(getApplicationContext());

        setContentView(R.layout.add_edit_vacation);

        long vacationId = (savedInstanceState != null) ?
                savedInstanceState.getLong(EXTRA_VACATION_ID) :
                getIntent().getLongExtra(EXTRA_VACATION_ID, -1);

        // In case there's an issue passing/retrieving the ID
        if(vacationId == -1){
            Toast.makeText(this,
                    "Error getting vacation details",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        TextView subtitle = findViewById(R.id.aevSubtitle);
        subtitle.setText(getText(R.string.edit_vacation_subtitle));

        aevTitle = findViewById(R.id.aevTitle);
        aevAccommodation = findViewById(R.id.aevAccommodation);
        aevStartDate = findViewById(R.id.aevStartDate);
        aevEndDate = findViewById(R.id.aevEndDate);
        notifySwitch = findViewById(R.id.switchNotifyMe);

        repo.getVacationById(vacationId).observe(this, vacation ->{
            this.vacation = vacation;
            aevTitle.setText(vacation.getMName());
            aevAccommodation.setText(vacation.getMAccommodation());
            startDate = vacation.getMStartDate();
            validStartDate = true;
            endDate = vacation.getMEndDate();
            validEndDate = true;
            aevStartDate.setText(formatDbDate(startDate));
            aevEndDate.setText(formatDbDate(endDate));
            notifySwitch.setChecked(vacation.getMNotifyOnStart());
        });

        Button cancelButton = findViewById(R.id.btnCancel);
        Button saveButton = findViewById(R.id.btnSaveVacation);

        aevStartDate.setOnClickListener(v -> showDatePicker(aevStartDate));
        aevEndDate.setOnClickListener(v -> showDatePicker(aevEndDate));
        cancelButton.setOnClickListener(v-> finish());
        saveButton.setOnClickListener(v -> {
            if(!vacationValid()) return;
            onSave();
        });
        //TODO: Implement onSave method

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_edit_vacation), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // 2022/02/12 -> 2/12/2022
    private String formatDbDate(String date){
        LocalDate tempDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        return tempDate.format(DateTimeFormatter.ofPattern("M/d/yyyy"));
    }
    // 2/12/2022 -> 2022/02/12
    private String formatUIDate(String date){
        LocalDate tempDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("M/d/yyyy"));
        return tempDate.format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
    }

    private void showDatePicker(EditText dateField){
        //TODO: Add validation on date ranges
        //aevStartDate must be before aevEndDAte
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
                    String tmpDate = formatUIDate(datePicked);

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

    private Boolean isValidStartDate(String newDate) {
        final String TAG = "Checking isValidDate";
        if (endDate == null) {
            Log.d(TAG, "End date is null, valid start");
            return true;
        }
        if (newDate.compareTo(endDate) <= 0) {
            Log.d(TAG, "End date: " + endDate + "Valid start date: " + newDate);
            return true;
        }
        Log.d(TAG, "Invalid start date: " + newDate);
        return false;
    }
    private Boolean isValidEndDate(String newDate) {
        final String TAG = "Checking isValidDate";
        if (startDate == null) {
            Log.d(TAG, "Start date is null, valid end date: " + newDate);
            return true;
        }
        if (newDate.compareTo(startDate) >= 0) {
            Log.d(TAG, "Start date: " + startDate + "Valid end date: " + newDate);
            return true;
        }
        Log.d(TAG, "Invalid end date: " + newDate);
        return false;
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

    @Override
    protected void onResume(){
        super.onResume();
    }

    @Override
    protected void onDestroy(){
        final String TAG = "EditVacationActivity onDestroy";
        Log.d(TAG, "Touching onDestroy method");
        super.onDestroy();
        // May not need this method.
    }
    private void onSave(){
        final String TAG = "onSave";
        Boolean doNotify = notifySwitch.isChecked();
        Boolean priorNotification = vacation.getMNotifyOnStart();
        //Need for cancelling the alert
        String priorName = vacation.getMName();

        vacation.setMName(aevTitle.getText().toString().trim());
        vacation.setMAccommodation(aevAccommodation.getText().toString().trim());
        vacation.setMStartDate(startDate);
        vacation.setMEndDate(endDate);
        vacation.setMNotifyOnStart(doNotify);

        Log.d(TAG, "Updating vacation with values: ");
        Log.d(TAG, "Title: " + vacation.getMName());
        Log.d(TAG, "Accommodation: " + vacation.getMAccommodation());
        Log.d(TAG, "Start Date: " + vacation.getMStartDate());
        Log.d(TAG, "Start Date: " + vacation.getMEndDate());
        Log.d(TAG, "Notify? " + notifySwitch.isChecked());

        try{
            repo.updateVacation(vacation);
        }
        catch (Exception err){
            Log.d(TAG, "Error updating vacation");
            finish();
        }
        if(doNotify && !priorNotification){
            Log.d(TAG, "Switch checked and not previously set on. Calling scheduleAlert()");
            scheduleVacationAlert(
                    getApplicationContext(),
                    vacation.getMName(),
                    vacation.getMId(),
                    vacation.getMStartDate(),
                    vacation.getMEndDate()
            );
        }
        else if(doNotify){
            Log.d(TAG, "Switch checked but already scheduled. Not calling scheduleAlert()");
        }
        else{
            Log.d(TAG, "Cancelling notifications for vacation");
            cancelVacationAlert(
                    getApplicationContext(),
                    priorName,
                    vacation.getMId()
                    );
        }
        finish();
    }



}
