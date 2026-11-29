package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.t0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CalendarConstraints f5497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateSelector f5498b;
    public final n c;
    public final int d;

    public a0(ContextThemeWrapper contextThemeWrapper, DateSelector dateSelector, CalendarConstraints calendarConstraints, n nVar) {
        Month month = calendarConstraints.f5469a;
        Month month2 = calendarConstraints.d;
        if (month.compareTo(month2) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (month2.compareTo(calendarConstraints.f5470b) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i9 = x.f5551f;
        Resources resources = contextThemeWrapper.getResources();
        int i10 = R$dimen.mtrl_calendar_day_height;
        this.d = (resources.getDimensionPixelSize(i10) * i9) + (u.f0(R.attr.windowFullscreen, contextThemeWrapper) ? contextThemeWrapper.getResources().getDimensionPixelSize(i10) : 0);
        this.f5497a = calendarConstraints;
        this.f5498b = dateSelector;
        this.c = nVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.t0
    public final int getItemCount() {
        return this.f5497a.f5472f;
    }

    @Override // androidx.recyclerview.widget.t0
    public final long getItemId(int i9) {
        Calendar calendarB = g0.b(this.f5497a.f5469a.f5488a);
        calendarB.add(2, i9);
        return new Month(calendarB).f5488a.getTimeInMillis();
    }

    @Override // androidx.recyclerview.widget.t0
    public final void onBindViewHolder(w1 w1Var, int i9) {
        z zVar = (z) w1Var;
        CalendarConstraints calendarConstraints = this.f5497a;
        Calendar calendarB = g0.b(calendarConstraints.f5469a.f5488a);
        calendarB.add(2, i9);
        Month month = new Month(calendarB);
        zVar.f5557a.setText(month.o());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) zVar.f5558b.findViewById(R$id.month_grid);
        if (materialCalendarGridView.a() == null || !month.equals(materialCalendarGridView.a().f5552a)) {
            x xVar = new x(month, this.f5498b, calendarConstraints);
            materialCalendarGridView.setNumColumns(month.d);
            materialCalendarGridView.setAdapter((ListAdapter) xVar);
        } else {
            materialCalendarGridView.invalidate();
            x xVarA = materialCalendarGridView.a();
            Iterator it = xVarA.c.iterator();
            while (it.hasNext()) {
                xVarA.d(materialCalendarGridView, ((Long) it.next()).longValue());
            }
            DateSelector dateSelector = xVarA.f5553b;
            if (dateSelector != null) {
                Iterator it2 = dateSelector.h().iterator();
                while (it2.hasNext()) {
                    xVarA.d(materialCalendarGridView, ((Long) it2.next()).longValue());
                }
                xVarA.c = dateSelector.h();
            }
        }
        materialCalendarGridView.setOnItemClickListener(new y(this, materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.t0
    public final w1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!u.f0(R.attr.windowFullscreen, viewGroup.getContext())) {
            return new z(linearLayout, false);
        }
        linearLayout.setLayoutParams(new f1(-1, this.d));
        return new z(linearLayout, true);
    }
}
