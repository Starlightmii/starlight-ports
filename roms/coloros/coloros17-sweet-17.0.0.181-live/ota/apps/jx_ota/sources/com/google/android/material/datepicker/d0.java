package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f5511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SingleDateSelector f5512h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, t tVar) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f5512h = singleDateSelector;
        this.f5511g = tVar;
    }

    @Override // com.google.android.material.datepicker.j
    public final void a() {
        this.f5511g.a();
    }

    @Override // com.google.android.material.datepicker.j
    public final void b(Long l4) {
        SingleDateSelector singleDateSelector = this.f5512h;
        if (l4 == null) {
            singleDateSelector.f5496a = null;
        } else {
            singleDateSelector.f5496a = l4;
        }
        this.f5511g.b(singleDateSelector.f5496a);
    }
}
