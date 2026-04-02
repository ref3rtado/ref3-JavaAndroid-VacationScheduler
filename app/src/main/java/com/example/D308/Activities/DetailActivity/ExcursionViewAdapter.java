package com.example.D308.Activities.DetailActivity;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.D308.R;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ExcursionViewAdapter extends RecyclerView.Adapter<ExcursionViewHolder>{

    private List<ExcursionListModel> excursions;
    private final ExcursionRowActions actions;

    public ExcursionViewAdapter(@NonNull List<ExcursionListModel> excursions,
                                @NonNull ExcursionRowActions actions){
        this.excursions = excursions;
        this.actions = actions;
    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup viewgroup, int viewType){
        View v = LayoutInflater.from(viewgroup.getContext())
                .inflate(R.layout.excursion_item_layout, viewgroup, false);
        return new ExcursionViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position){
        ExcursionListModel excursion = excursions.get(position);

        holder.name.setText(excursion.name);
        holder.date.setText(
                String.format("%s", formatDate(excursion.date))
        );

        if(excursion.doNotify) {
            holder.alarmStatus.setImageResource(R.drawable.outline_alarm_on_24);
        }
        else {
            holder.alarmStatus.setImageResource(R.drawable.outline_alarm_off_24);
        }

        holder.moreIcon.setOnClickListener(v -> showRowMenu(v, excursion));
    }

    public int getItemCount(){
        return excursions.size();
    }

    private String formatDate(String date){
        LocalDate tempDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        return tempDate.format(DateTimeFormatter.ofPattern("M/d/yyyy"));
    }

    public void setExcursions(@NonNull List<ExcursionListModel> newExcursions){
        this.excursions = newExcursions;
        notifyDataSetChanged();
    }

    private void showRowMenu(@NonNull View view, @NonNull ExcursionListModel item){
        PopupMenu popup = new PopupMenu(view.getContext(), view);
        popup.getMenuInflater().inflate(R.menu.excursion_item_dropmenu, popup.getMenu());

        popup.setOnMenuItemClickListener(menuItem -> {
            int id = menuItem.getItemId();
            if (id == R.id.action_edit) {
                actions.onEditExcursion(item);
                return true;
            } else if (id == R.id.action_delete) {
                actions.onDeleteExcursion(item);
                return true;
            }
            return false;
        });

        popup.show();
    }

}
