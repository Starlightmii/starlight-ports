package com.google.android.material.datepicker;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f1;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class q extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f4466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialButton f4467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f4468c;

    public q(s sVar, c0 c0Var, MaterialButton materialButton) {
        this.f4468c = sVar;
        this.f4466a = c0Var;
        this.f4467b = materialButton;
    }

    @Override // androidx.recyclerview.widget.f1
    public final void onScrollStateChanged(RecyclerView recyclerView, int i7) {
        if (i7 == 0) {
            recyclerView.announceForAccessibility(this.f4467b.getText());
        }
    }

    @Override // androidx.recyclerview.widget.f1
    public final void onScrolled(RecyclerView recyclerView, int i7, int i10) {
        s sVar = this.f4468c;
        int iO0 = i7 < 0 ? ((LinearLayoutManager) sVar.f4478i.getLayoutManager()).O0() : ((LinearLayoutManager) sVar.f4478i.getLayoutManager()).P0();
        CalendarConstraints calendarConstraints = this.f4466a.f4432a;
        Calendar calendarB = i0.b(calendarConstraints.f4395a.f4407a);
        calendarB.add(2, iO0);
        sVar.f4474e = new Month(calendarB);
        Calendar calendarB2 = i0.b(calendarConstraints.f4395a.f4407a);
        calendarB2.add(2, iO0);
        this.f4467b.setText(new Month(calendarB2).o());
    }
}
