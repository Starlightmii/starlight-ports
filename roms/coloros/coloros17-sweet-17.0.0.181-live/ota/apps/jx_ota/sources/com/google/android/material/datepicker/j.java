package com.google.android.material.datepicker;

import android.text.TextUtils;
import com.google.android.material.R$string;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends TextWatcherAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f5521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SimpleDateFormat f5522b;
    public final CalendarConstraints c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f5523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f5524f;

    public j(String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f5522b = simpleDateFormat;
        this.f5521a = textInputLayout;
        this.c = calendarConstraints;
        this.d = textInputLayout.getContext().getString(R$string.mtrl_picker_out_of_range);
        this.f5523e = new h(this, str);
    }

    public abstract void a();

    public abstract void b(Long l4);

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        CalendarConstraints calendarConstraints = this.c;
        TextInputLayout textInputLayout = this.f5521a;
        h hVar = this.f5523e;
        textInputLayout.removeCallbacks(hVar);
        textInputLayout.removeCallbacks(this.f5524f);
        textInputLayout.setError(null);
        b(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.f5522b.parse(charSequence.toString());
            textInputLayout.setError(null);
            long time = date.getTime();
            if (calendarConstraints.c.e(time) && calendarConstraints.f5469a.n(1) <= time) {
                Month month = calendarConstraints.f5470b;
                if (time <= month.n(month.f5490e)) {
                    b(Long.valueOf(date.getTime()));
                    return;
                }
            }
            i iVar = new i(this, 0, time);
            this.f5524f = iVar;
            textInputLayout.postDelayed(iVar, 1000L);
        } catch (ParseException unused) {
            textInputLayout.postDelayed(hVar, 1000L);
        }
    }
}
