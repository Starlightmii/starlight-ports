package com.google.android.material.datepicker;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class x extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5551f = g0.f(null).getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f5552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateSelector f5553b;
    public Collection c;
    public androidx.constraintlayout.motion.widget.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CalendarConstraints f5554e;

    public x(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints) {
        this.f5552a = month;
        this.f5553b = dateSelector;
        this.f5554e = calendarConstraints;
        this.c = dateSelector.h();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i9) {
        Month month = this.f5552a;
        if (i9 < month.m() || i9 > b()) {
            return null;
        }
        return Long.valueOf(month.n((i9 - month.m()) + 1));
    }

    public final int b() {
        Month month = this.f5552a;
        return (month.m() + month.f5490e) - 1;
    }

    public final void c(TextView textView, long j2) {
        c cVar;
        if (textView == null) {
            return;
        }
        if (this.f5554e.c.e(j2)) {
            textView.setEnabled(true);
            Iterator it = this.f5553b.h().iterator();
            while (it.hasNext()) {
                if (g0.a(j2) == g0.a(((Long) it.next()).longValue())) {
                    cVar = (c) this.d.f1009b;
                }
            }
            cVar = g0.e().getTimeInMillis() == j2 ? (c) this.d.c : (c) this.d.f1008a;
        } else {
            textView.setEnabled(false);
            cVar = (c) this.d.f1012g;
        }
        cVar.d(textView);
    }

    public final void d(MaterialCalendarGridView materialCalendarGridView, long j2) {
        Month monthL = Month.l(j2);
        Month month = this.f5552a;
        if (monthL.equals(month)) {
            Calendar calendarB = g0.b(month.f5488a);
            calendarB.setTimeInMillis(j2);
            c((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().f5552a.m() + (calendarB.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j2);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Month month = this.f5552a;
        return month.f5490e + month.m();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        return i9 / this.f5552a.d;
    }

    @Override // android.widget.Adapter
    public final View getView(int i9, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.d == null) {
            this.d = new androidx.constraintlayout.motion.widget.g(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day, viewGroup, false);
        }
        Month month = this.f5552a;
        int iM = i9 - month.m();
        if (iM < 0 || iM >= month.f5490e) {
            textView.setVisibility(8);
            textView.setEnabled(false);
        } else {
            int i10 = iM + 1;
            textView.setTag(month);
            textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i10)));
            long jN = month.n(i10);
            if (month.c == new Month(g0.e()).c) {
                DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("MMMEd", Locale.getDefault());
                instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
                textView.setContentDescription(instanceForSkeleton.format(new Date(jN)));
            } else {
                DateFormat instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("yMMMEd", Locale.getDefault());
                instanceForSkeleton2.setTimeZone(TimeZone.getTimeZone("UTC"));
                textView.setContentDescription(instanceForSkeleton2.format(new Date(jN)));
            }
            textView.setVisibility(0);
            textView.setEnabled(true);
        }
        Long item = getItem(i9);
        if (item != null) {
            c(textView, item.longValue());
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
