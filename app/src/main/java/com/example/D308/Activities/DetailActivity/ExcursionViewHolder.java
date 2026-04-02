package com.example.D308.Activities.DetailActivity;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D308.R;

public class ExcursionViewHolder extends RecyclerView.ViewHolder{

    TextView name;
    TextView date;
    ImageButton moreIcon;
    ImageView alarmStatus;

    ExcursionViewHolder(@NonNull View itemView){
        super(itemView);
        name = itemView.findViewById(R.id.excursion_name);
        date = itemView.findViewById(R.id.excursion_date);
        moreIcon = itemView.findViewById(R.id.btn_excursion_options);
        alarmStatus = itemView.findViewById(R.id.alarm_image);
    }
}
