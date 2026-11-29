package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.p0;
import androidx.recyclerview.widget.s1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CalendarConstraints f4432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateSelector f4433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f4434c;
    public final int d;

    public c0(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, CalendarConstraints calendarConstraints, o oVar) {
        Month month = calendarConstraints.f4395a;
        Month month2 = calendarConstraints.d;
        if (month.compareTo(month2) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (month2.compareTo(calendarConstraints.f4396b) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i7 = z.f4510f;
        Resources resources = contextThemeWrapper.getResources();
        int i10 = R$dimen.mtrl_calendar_day_height;
        this.d = (resources.getDimensionPixelSize(i10) * i7) + (w.m(contextThemeWrapper, R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(i10) : 0);
        this.f4432a = calendarConstraints;
        this.f4433b = dateSelector;
        this.f4434c = oVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.p0
    public final int getItemCount() {
        return this.f4432a.f4399f;
    }

    @Override // androidx.recyclerview.widget.p0
    public final long getItemId(int i7) {
        Calendar calendarB = i0.b(this.f4432a.f4395a.f4407a);
        calendarB.add(2, i7);
        return new Month(calendarB).f4407a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.p0
    public final void onBindViewHolder(s1 s1Var, int i7) {
        b0 b0Var = (b0) s1Var;
        CalendarConstraints calendarConstraints = this.f4432a;
        Calendar calendarB = i0.b(calendarConstraints.f4395a.f4407a);
        calendarB.add(2, i7);
        Month month = new Month(calendarB);
        b0Var.f4423a.setText(month.o());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) b0Var.f4424b.findViewById(R$id.month_grid);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().f4511a)) {
            z zVar = new z(month, this.f4433b, calendarConstraints);
            materialCalendarGridView.setNumColumns(month.d);
            materialCalendarGridView.setAdapter((ListAdapter) zVar);
        } else {
            materialCalendarGridView.invalidate();
            z zVarA = materialCalendarGridView.a();
            Iterator it = zVarA.f4513c.iterator();
            while (it.hasNext()) {
                zVarA.d(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            DateSelector dateSelector = zVarA.f4512b;
            if (dateSelector != null) {
                ArrayList arrayListH = dateSelector.h();
                int size = arrayListH.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayListH.get(i10);
                    i10++;
                    zVarA.d(materialCalendarGridView, ((Long) obj).longValue());
                }
                zVarA.f4513c = dateSelector.h();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new a0(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.p0
    public final s1 onCreateViewHolder(ViewGroup viewGroup, int i7) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!w.m(viewGroup.getContext(), R.attr.windowFullscreen)) {
            return new b0(linearLayout, false);
        }
        linearLayout.setLayoutParams(new b1(-1, this.d));
        return new b0(linearLayout, true);
    }
}
