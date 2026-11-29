package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class j0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f4453b;

    public j0(l0 l0Var, int i7) {
        this.f4453b = l0Var;
        this.f4452a = i7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l0 l0Var = this.f4453b;
        Month monthK = Month.k(this.f4452a, l0Var.f4460a.f4474e.f4408b);
        s sVar = l0Var.f4460a;
        CalendarConstraints calendarConstraints = sVar.d;
        Month month = calendarConstraints.f4395a;
        if (monthK.compareTo(month) < 0) {
            monthK = month;
        } else {
            Month month2 = calendarConstraints.f4396b;
            if (monthK.compareTo(month2) > 0) {
                monthK = month2;
            }
        }
        sVar.k(monthK);
        sVar.l(1);
    }
}
