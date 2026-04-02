package com.example.D308.Activities.MainActivity;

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

public class VacationViewAdapter
        extends RecyclerView.Adapter<VacationViewHolder> {

    private List<VacationListModel> vacations;
    private final VacationRowActions actions;

    public VacationViewAdapter(@NonNull List<VacationListModel> vacations,
                               @NonNull VacationRowActions actions){
        this.vacations = vacations;
        this.actions = actions;
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(@NonNull ViewGroup viewgroup, int viewType){
        View v = LayoutInflater.from(viewgroup.getContext())
                .inflate(R.layout.vacation_item_layout, viewgroup, false);
        return new VacationViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VacationViewHolder holder, int position){
        VacationListModel vacation = vacations.get(position);

        holder.name.setText(vacation.name);
        holder.date.setText(
                String.format("%s - %s",
                        formatDate(vacation.startDate),
                        formatDate(vacation.endDate))
        );
        if (vacation.doNotify) {
            holder.alarmStatus.setImageResource(R.drawable.outline_alarm_on_24);
        }
        else {
            holder.alarmStatus.setImageResource(R.drawable.outline_alarm_off_24);
        }

        holder.itemView.setOnClickListener(v -> actions.onRowClicked(vacation));
        holder.moreIcon.setOnClickListener(v -> showRowMenu(v, vacation));
    }

    @Override
    public int getItemCount() {
        return vacations.size();
    }

    private String formatDate(String date){
        LocalDate tempDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        return tempDate.format(DateTimeFormatter.ofPattern("M/d/yyyy"));
    }

    public void setVacations(@NonNull List<VacationListModel> newVacations){
        this.vacations = newVacations;
        notifyDataSetChanged();
    }

    private void showRowMenu(@NonNull View view, @NonNull VacationListModel item){
        PopupMenu popup = new PopupMenu(view.getContext(), view);
        popup.getMenuInflater().inflate(R.menu.vacation_item_dropmenu, popup.getMenu());

        popup.setOnMenuItemClickListener(menuItem -> {
            int id = menuItem.getItemId();
            if (id == R.id.action_view) {
                actions.onViewDetails(item);
                return true;
            } else if (id == R.id.action_share) {
                actions.onShare(item);
                return true;
            }
            return false;
        });

        popup.show();
    }

}
