package com.example.D308.Activities.MainActivity;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D308.R;

public class VacationViewHolder extends RecyclerView.ViewHolder{
    TextView name;
    TextView date;
    ImageButton moreIcon;
    ImageView alarmStatus;

    VacationViewHolder(@NonNull View itemView) {
        super(itemView);
        name = itemView.findViewById(R.id.vacation_name);
        date = itemView.findViewById(R.id.vacation_date);
        moreIcon = itemView.findViewById(R.id.more_button);
        alarmStatus = itemView.findViewById(R.id.alarm_image);
    }
}
