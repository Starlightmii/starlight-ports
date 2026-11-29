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
    public final TextInputLayout f4447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SimpleDateFormat f4448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CalendarConstraints f4449c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f4450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f4451f;

    public j(String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f4448b = simpleDateFormat;
        this.f4447a = textInputLayout;
        this.f4449c = calendarConstraints;
        this.d = textInputLayout.getContext().getString(R$string.mtrl_picker_out_of_range);
        this.f4450e = new h(this, str);
    }

    public abstract void a();

    public abstract void b(Long l2);

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i10, int i11) {
        CalendarConstraints calendarConstraints = this.f4449c;
        TextInputLayout textInputLayout = this.f4447a;
        h hVar = this.f4450e;
        textInputLayout.removeCallbacks(hVar);
        textInputLayout.removeCallbacks(this.f4451f);
        textInputLayout.setError(null);
        b(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.f4448b.parse(charSequence.toString());
            textInputLayout.setError(null);
            long time = date.getTime();
            if (calendarConstraints.f4397c.e(time) && calendarConstraints.f4395a.n(1) <= time) {
                Month month = calendarConstraints.f4396b;
                if (time <= month.n(month.f4410e)) {
                    b(Long.valueOf(date.getTime()));
                    return;
                }
            }
            i iVar = new i(this, time);
            this.f4451f = iVar;
            textInputLayout.postDelayed(iVar, 1000L);
        } catch (ParseException unused) {
            textInputLayout.postDelayed(hVar, 1000L);
        }
    }
}
