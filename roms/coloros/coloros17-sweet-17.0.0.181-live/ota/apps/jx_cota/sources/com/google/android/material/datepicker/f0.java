package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f4440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SingleDateSelector f4441h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(SingleDateSelector singleDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, v vVar) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f4441h = singleDateSelector;
        this.f4440g = vVar;
    }

    @Override // com.google.android.material.datepicker.j
    public final void a() {
        this.f4440g.a();
    }

    @Override // com.google.android.material.datepicker.j
    public final void b(Long l2) {
        SingleDateSelector singleDateSelector = this.f4441h;
        if (l2 == null) {
            singleDateSelector.f4417a = null;
        } else {
            singleDateSelector.f4417a = l2;
        }
        this.f4440g.b(singleDateSelector.f4417a);
    }
}
