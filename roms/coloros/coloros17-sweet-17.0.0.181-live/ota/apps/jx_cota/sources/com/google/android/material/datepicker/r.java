package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f4470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s f4471c;

    public /* synthetic */ r(s sVar, c0 c0Var, int i7) {
        this.f4469a = i7;
        this.f4471c = sVar;
        this.f4470b = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4469a) {
            case 0:
                s sVar = this.f4471c;
                int iO0 = ((LinearLayoutManager) sVar.f4478i.getLayoutManager()).O0() + 1;
                if (iO0 < sVar.f4478i.getAdapter().getItemCount()) {
                    Calendar calendarB = i0.b(this.f4470b.f4432a.f4395a.f4407a);
                    calendarB.add(2, iO0);
                    sVar.k(new Month(calendarB));
                }
                break;
            default:
                s sVar2 = this.f4471c;
                int iP0 = ((LinearLayoutManager) sVar2.f4478i.getLayoutManager()).P0() - 1;
                if (iP0 >= 0) {
                    Calendar calendarB2 = i0.b(this.f4470b.f4432a.f4395a.f4407a);
                    calendarB2.add(2, iP0);
                    sVar2.k(new Month(calendarB2));
                }
                break;
        }
    }
}
