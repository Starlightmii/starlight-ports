package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j1;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class p extends j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f5532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f5533b;
    public final /* synthetic */ MaterialCalendar c;

    public p(MaterialCalendar materialCalendar, a0 a0Var, MaterialButton materialButton) {
        this.c = materialCalendar;
        this.f5532a = a0Var;
        this.f5533b = materialButton;
    }

    @Override // androidx.recyclerview.widget.j1
    public final void onScrollStateChanged(RecyclerView recyclerView, int i9) {
        if (i9 == 0) {
            recyclerView.announceForAccessibility(this.f5533b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.j1
    public final void onScrolled(RecyclerView recyclerView, int i9, int i10) {
        MaterialCalendar materialCalendar = this.c;
        int iO0 = i9 < 0 ? ((LinearLayoutManager) materialCalendar.f5482g0.getLayoutManager()).O0() : ((LinearLayoutManager) materialCalendar.f5482g0.getLayoutManager()).P0();
        CalendarConstraints calendarConstraints = this.f5532a.f5497a;
        Calendar calendarB = g0.b(calendarConstraints.f5469a.f5488a);
        calendarB.add(2, iO0);
        materialCalendar.f5479c0 = new Month(calendarB);
        Calendar calendarB2 = g0.b(calendarConstraints.f5469a.f5488a);
        calendarB2.add(2, iO0);
        this.f5533b.setText(new Month(calendarB2).o());
    }
}
