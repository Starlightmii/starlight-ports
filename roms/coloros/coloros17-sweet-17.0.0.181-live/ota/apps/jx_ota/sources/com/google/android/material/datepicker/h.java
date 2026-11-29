package com.google.android.material.datepicker;

import android.content.Context;
import com.google.android.material.R$string;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f5515b;

    public h(j jVar, String str) {
        this.f5515b = jVar;
        this.f5514a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f5515b;
        TextInputLayout textInputLayout = jVar.f5521a;
        SimpleDateFormat simpleDateFormat = jVar.f5522b;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(R$string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R$string.mtrl_picker_invalid_format_use), this.f5514a) + "\n" + String.format(context.getString(R$string.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(g0.e().getTimeInMillis()))));
        jVar.a();
    }
}
