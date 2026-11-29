package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f5535b;
    public final /* synthetic */ MaterialCalendar c;

    public /* synthetic */ q(MaterialCalendar materialCalendar, a0 a0Var, int i9) {
        this.f5534a = i9;
        this.c = materialCalendar;
        this.f5535b = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5534a) {
            case 0:
                MaterialCalendar materialCalendar = this.c;
                int iO0 = ((LinearLayoutManager) materialCalendar.f5482g0.getLayoutManager()).O0() + 1;
                if (iO0 < materialCalendar.f5482g0.getAdapter().getItemCount()) {
                    Calendar calendarB = g0.b(this.f5535b.f5497a.f5469a.f5488a);
                    calendarB.add(2, iO0);
                    materialCalendar.b0(new Month(calendarB));
                }
                break;
            default:
                MaterialCalendar materialCalendar2 = this.c;
                int iP0 = ((LinearLayoutManager) materialCalendar2.f5482g0.getLayoutManager()).P0() - 1;
                if (iP0 >= 0) {
                    Calendar calendarB2 = g0.b(this.f5535b.f5497a.f5469a.f5488a);
                    calendarB2.add(2, iP0);
                    materialCalendar2.b0(new Month(calendarB2));
                }
                break;
        }
    }
}
