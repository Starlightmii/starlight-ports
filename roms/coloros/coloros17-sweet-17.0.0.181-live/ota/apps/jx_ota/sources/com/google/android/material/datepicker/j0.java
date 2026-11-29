package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCalendar f5525a;

    public j0(MaterialCalendar materialCalendar) {
        this.f5525a = materialCalendar;
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.f5525a.f5478b0.f5471e;
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        i0 i0Var = (i0) w1Var;
        MaterialCalendar materialCalendar = this.f5525a;
        int i10 = materialCalendar.f5478b0.f5469a.c + i9;
        String string = i0Var.f5520a.getContext().getString(R$string.mtrl_picker_navigate_to_year_description);
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i10));
        TextView textView = i0Var.f5520a;
        textView.setText(str);
        textView.setContentDescription(String.format(string, Integer.valueOf(i10)));
        androidx.constraintlayout.motion.widget.g gVar = materialCalendar.f5480e0;
        Calendar calendarE = g0.e();
        c cVar = (c) (calendarE.get(1) == i10 ? gVar.f1011f : gVar.d);
        Iterator it = materialCalendar.f5477a0.h().iterator();
        while (it.hasNext()) {
            calendarE.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarE.get(1) == i10) {
                cVar = (c) gVar.f1010e;
            }
        }
        cVar.d(textView);
        textView.setOnClickListener(new h0(this, i10));
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        return new i0((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_year, viewGroup, false));
    }
}
