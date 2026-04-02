package com.example.D308.Activities.DetailActivity;

import androidx.annotation.NonNull;

public interface ExcursionRowActions {
    void onEditExcursion(@NonNull ExcursionListModel excursion);
    void onDeleteExcursion(@NonNull ExcursionListModel excursion);
}
