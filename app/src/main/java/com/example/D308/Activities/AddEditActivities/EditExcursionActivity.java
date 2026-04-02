package com.example.D308.Activities.AddEditActivities;

import static com.example.D308.Relay.NotificationScheduler.cancelExcursionAlert;
import static com.example.D308.Relay.NotificationScheduler.cancelVacationAlert;
import static com.example.D308.Relay.NotificationScheduler.scheduleExcursionAlert;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.D308.Database.AppRepository;
import com.example.D308.Entities.Excursion;
import com.example.D308.R;
import com.google.android.material.materialswitch.MaterialSwitch;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Locale;

public class EditExcursionActivity extends AppCompatActivity {

    public static final String EXTRA_EXCURSION_ID = "com.example.D308.EXTRA_EXCURSION_ID";
    public static final String EXTRA_VACATION_ID =
            "com.example.D308.Activities.AddEditActivities.EXTRA_VACATION_ID";
    public static final String EXTRA_VAC_STARTDATE =
            "com.example.D308.Activities.AddEditActivities.EXTRA_VAC_STARTDATE";
    public static final String EXTRA_VAC_ENDDATE =
            "com.example.D308.Activities.AddEditActivities.EXTRA_VAC_ENDDATE";
    private EditText aeeDate, aeeTitle;
    private Button cancelButton, saveButton;
    private Long vacationId;
    private Long excursionId;
    private Excursion excursion;
    private Boolean validDate = false;
    private String vacStartDate, vacEndDate, mExcursionDate;
    private AppRepository repo;
    private TextView dateError, vacationDateRange;
    private MaterialSwitch notifySwitch;

    protected void onCreate(Bundle savedInstanceState) {
        //TODO: Pass and fill EditText fields with existing values
        super.onCreate(savedInstanceState);
        repo = AppRepository.getInstance(getApplicationContext());
        setContentView(R.layout.add_edit_excursion);

        long excursionId = (savedInstanceState != null) ?
                savedInstanceState.getLong(EXTRA_EXCURSION_ID) :
                getIntent().getLongExtra(EXTRA_EXCURSION_ID, -1);

        // In case there's an issue passing/retrieving the ID
        if(excursionId == -1){
            Toast.makeText(this,
                    "Error getting excursion details",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        vacationId = getIntent().getLongExtra(EXTRA_VACATION_ID, -1);
        excursionId = getIntent().getLongExtra(EXTRA_EXCURSION_ID, -1);
        vacStartDate = getIntent().getStringExtra(EXTRA_VAC_STARTDATE);
        vacEndDate = getIntent().getStringExtra(EXTRA_VAC_ENDDATE);

        TextView subtitle = findViewById(R.id.aeeSubtitle);
        subtitle.setText(getText(R.string.edit_excursion_subtitle));

        aeeTitle = findViewById(R.id.aeeTitle);
        aeeDate = findViewById(R.id.aeeDate);
        cancelButton = findViewById(R.id.btnCancel);
        saveButton = findViewById(R.id.btnSaveExcursion);
        dateError = findViewById(R.id.date_error);
        vacationDateRange = findViewById(R.id.vacation_date_range_field);
        notifySwitch = findViewById(R.id.switch_notify_me);

        vacationDateRange.setText(String.format("%s  -  %s",
                formatDbDate(vacStartDate),
                formatDbDate(vacEndDate))
        );

        repo.getExcursionById(excursionId).observe(this, excursion ->{
            this.excursion = excursion;
            aeeTitle.setText(excursion.getMExcursionName());
            mExcursionDate = excursion.getMExcursionDate();
            validDate = true;
            aeeDate.setText(formatDbDate(mExcursionDate));
            notifySwitch.setChecked(excursion.getMNotifyOnDate());
        });

        aeeDate.setOnClickListener(v -> showDatePicker(aeeDate));

        saveButton.setOnClickListener(v -> onSave());
        cancelButton.setOnClickListener(v -> finish());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.add_edit_excursion), (v, insets) -> {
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
        //aeeDate must be between vacation date range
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

                    if (tmpDate.compareTo(vacStartDate) >= 0 && tmpDate.compareTo(vacEndDate) <= 0){
                        mExcursionDate = tmpDate;
                        aeeDate.setError(null);
                        dateError.setVisibility(View.GONE);
                        validDate = true;
                    }
                    else {
                        aeeDate.setError("Invalid date");
                        dateError.setVisibility(View.VISIBLE);
                        validDate = false;
                    }
                }, year, month, day
        );
        datePicker.show();
    }

    @Override
    protected void onResume(){
        super.onResume();
    }

    private void onSave(){
        final String TAG = "onSave";
        if (!validExcursion()) return;
        boolean doNotify = notifySwitch.isChecked();
        Boolean priorNotification = excursion.getMNotifyOnDate();
        //Need for cancelling the alert
        String priorName = excursion.getMExcursionName();

        Log.d(TAG, "Saving excursion with ID " + excursionId + " to vacation with ID " + vacationId);
        Log.d(TAG, "Title: " + aeeTitle.getText().toString());
        Log.d(TAG, "Date (db formatted): " + mExcursionDate);
        Log.d(TAG, "Valid date? " + validDate.toString());
        Log.d(TAG, "Notify? " + notifySwitch.isChecked());

        Excursion e = this.excursion;
        e.setMExcursionName(aeeTitle.getText().toString().trim());
        e.setMExcursionDate(mExcursionDate);
        e.setMNotifyOnDate(notifySwitch.isChecked());

        try {
            repo.updateExcursion(e);
        }
        catch(Exception err){
            Log.d(TAG, "Error updating excursion");
            finish();
        }
        if(doNotify && !priorNotification){
            Log.d(TAG, "Switch checked and not previously set on. Calling scheduleAlert()");
            scheduleExcursionAlert(
                    getApplicationContext(),
                    excursion.getMExcursionName(),
                    excursion.getMId(),
                    excursion.getMExcursionDate()
            );
        }
        else if(doNotify){
            Log.d(TAG, "Switch checked but already scheduled. Not calling scheduleAlert()");
        }
        else {
            Log.d(TAG, "Cancelling notifications for excursion");
            cancelExcursionAlert(
                    getApplicationContext(),
                    priorName,
                    excursion.getMId()
            );
        }

        finish();
    }

    private Boolean validExcursion(){
        if (aeeTitle.getText() == null || aeeTitle.getText().length() == 0){
            Toast.makeText(this, "Please enter excursion name", Toast.LENGTH_SHORT)
                    .show();
            aeeTitle.setError("Excursion title required");
            return false;
        }
        if (!validDate) {
            Toast.makeText(this, "Please enter a valid date", Toast.LENGTH_SHORT)
                    .show();
            aeeTitle.setError("Excursion title required");
            return false;
        }

        aeeTitle.setError(null);
        return true;
    }
}
