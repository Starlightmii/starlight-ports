package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f5517b;

    public h0(j0 j0Var, int i9) {
        this.f5517b = j0Var;
        this.f5516a = i9;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j0 j0Var = this.f5517b;
        Month monthK = Month.k(this.f5516a, j0Var.f5525a.f5479c0.f5489b);
        CalendarConstraints calendarConstraints = j0Var.f5525a.f5478b0;
        Month month = calendarConstraints.f5469a;
        if (monthK.compareTo(month) < 0) {
            monthK = month;
        } else {
            Month month2 = calendarConstraints.f5470b;
            if (monthK.compareTo(month2) > 0) {
                monthK = month2;
            }
        }
        j0Var.f5525a.b0(monthK);
        j0Var.f5525a.c0(MaterialCalendar.CalendarSelector.DAY);
    }
}
