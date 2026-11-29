package com.google.android.material.datepicker;

import android.content.Context;
import com.google.android.material.R$string;
import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f4443b;

    public h(j jVar, String str) {
        this.f4443b = jVar;
        this.f4442a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f4443b;
        TextInputLayout textInputLayout = jVar.f4447a;
        SimpleDateFormat simpleDateFormat = jVar.f4448b;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(R$string.mtrl_picker_invalid_format) + StringUtils.LF + String.format(context.getString(R$string.mtrl_picker_invalid_format_use), this.f4442a) + StringUtils.LF + String.format(context.getString(R$string.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(i0.e().getTimeInMillis()))));
        jVar.a();
    }
}
