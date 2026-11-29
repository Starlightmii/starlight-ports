package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class k extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f4454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4456c;

    public k() {
        Calendar calendarF = i0.f(null);
        this.f4454a = calendarF;
        this.f4455b = calendarF.getMaximum(7);
        this.f4456c = calendarF.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f4455b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        int i10 = this.f4455b;
        if (i7 >= i10) {
            return null;
        }
        int i11 = i7 + this.f4456c;
        if (i11 > i10) {
            i11 -= i10;
        }
        return Integer.valueOf(i11);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i10 = i7 + this.f4456c;
        int i11 = this.f4455b;
        if (i10 > i11) {
            i10 -= i11;
        }
        Calendar calendar = this.f4454a;
        calendar.set(7, i10);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R$string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
