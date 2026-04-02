package com.example.D308.Activities.MainActivity;

import androidx.annotation.NonNull;

public interface VacationRowActions {
    void onRowClicked(@NonNull VacationListModel vacation);
    void onViewDetails(@NonNull VacationListModel vacation);
    void onShare(@NonNull VacationListModel vacation);
}
