package com.google.android.material.datepicker;

import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.u f5537b;

    public /* synthetic */ r(int i9, androidx.fragment.app.u uVar) {
        this.f5536a = i9;
        this.f5537b = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5536a) {
            case 0:
                u uVar = (u) this.f5537b;
                Iterator it = uVar.f5542o0.iterator();
                if (!it.hasNext()) {
                    uVar.a0(false, false);
                    return;
                } else {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    uVar.d0().getClass();
                    throw null;
                }
            case 1:
                u uVar2 = (u) this.f5537b;
                Iterator it2 = uVar2.f5543p0.iterator();
                while (it2.hasNext()) {
                    ((View.OnClickListener) it2.next()).onClick(view);
                }
                uVar2.a0(false, false);
                return;
            case 2:
                u uVar3 = (u) this.f5537b;
                uVar3.I0.setEnabled(uVar3.d0().g());
                uVar3.G0.toggle();
                uVar3.i0(uVar3.G0);
                uVar3.g0();
                return;
            default:
                MaterialCalendar materialCalendar = (MaterialCalendar) this.f5537b;
                MaterialCalendar.CalendarSelector calendarSelector = materialCalendar.d0;
                MaterialCalendar.CalendarSelector calendarSelector2 = MaterialCalendar.CalendarSelector.YEAR;
                if (calendarSelector == calendarSelector2) {
                    materialCalendar.c0(MaterialCalendar.CalendarSelector.DAY);
                    return;
                } else {
                    if (calendarSelector == MaterialCalendar.CalendarSelector.DAY) {
                        materialCalendar.c0(calendarSelector2);
                        return;
                    }
                    return;
                }
        }
    }
}
