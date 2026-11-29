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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class z extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f4510f = i0.f(null).getMaximum(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f4511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateSelector f4512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Collection f4513c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CalendarConstraints f4514e;

    public z(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints) {
        this.f4511a = month;
        this.f4512b = dateSelector;
        this.f4514e = calendarConstraints;
        this.f4513c = dateSelector.h();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i7) {
        Month month = this.f4511a;
        if (i7 < month.m() || i7 > b()) {
            return null;
        }
        return Long.valueOf(month.n((i7 - month.m()) + 1));
    }

    public final int b() {
        Month month = this.f4511a;
        return (month.m() + month.f4410e) - 1;
    }

    public final void c(TextView textView, long j) {
        x1.j0 j0Var;
        if (textView == null) {
            return;
        }
        int i7 = 0;
        if (this.f4514e.f4397c.e(j)) {
            textView.setEnabled(true);
            ArrayList arrayListH = this.f4512b.h();
            int size = arrayListH.size();
            while (i7 < size) {
                Object obj = arrayListH.get(i7);
                i7++;
                if (i0.a(j) == i0.a(((Long) obj).longValue())) {
                    j0Var = this.d.f4426b;
                }
            }
            j0Var = i0.e().getTimeInMillis() == j ? this.d.f4427c : this.d.f4425a;
        } else {
            textView.setEnabled(false);
            j0Var = this.d.f4430g;
        }
        j0Var.d(textView);
    }

    public final void d(MaterialCalendarGridView materialCalendarGridView, long j) {
        Month monthL = Month.l(j);
        Month month = this.f4511a;
        if (monthL.equals(month)) {
            Calendar calendarB = i0.b(month.f4407a);
            calendarB.setTimeInMillis(j);
            c((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().f4511a.m() + (calendarB.get(5) - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        Month month = this.f4511a;
        return month.f4410e + month.m();
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7 / this.f4511a.d;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.d == null) {
            this.d = new c(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day, viewGroup, false);
        }
        Month month = this.f4511a;
        int iM = i7 - month.m();
        if (iM < 0 || iM >= month.f4410e) {
            textView.setVisibility(8);
            textView.setEnabled(false);
        } else {
            int i10 = iM + 1;
            textView.setTag(month);
            textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i10)));
            long jN = month.n(i10);
            if (month.f4409c == new Month(i0.e()).f4409c) {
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
        Long item = getItem(i7);
        if (item == null) {
            return textView;
        }
        c(textView, item.longValue());
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
