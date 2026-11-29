package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f5506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f5507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f5508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ t f5509j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ RangeDateSelector f5510p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(RangeDateSelector rangeDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, t tVar, int i9) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f5506g = i9;
        this.f5510p = rangeDateSelector;
        this.f5507h = textInputLayout2;
        this.f5508i = textInputLayout3;
        this.f5509j = tVar;
    }

    @Override // com.google.android.material.datepicker.j
    public final void a() {
        switch (this.f5506g) {
            case 0:
                RangeDateSelector rangeDateSelector = this.f5510p;
                rangeDateSelector.d = null;
                RangeDateSelector.a(rangeDateSelector, this.f5507h, this.f5508i, this.f5509j);
                break;
            default:
                RangeDateSelector rangeDateSelector2 = this.f5510p;
                rangeDateSelector2.f5495e = null;
                RangeDateSelector.a(rangeDateSelector2, this.f5507h, this.f5508i, this.f5509j);
                break;
        }
    }

    @Override // com.google.android.material.datepicker.j
    public final void b(Long l4) {
        switch (this.f5506g) {
            case 0:
                RangeDateSelector rangeDateSelector = this.f5510p;
                rangeDateSelector.d = l4;
                RangeDateSelector.a(rangeDateSelector, this.f5507h, this.f5508i, this.f5509j);
                break;
            default:
                RangeDateSelector rangeDateSelector2 = this.f5510p;
                rangeDateSelector2.f5495e = l4;
                RangeDateSelector.a(rangeDateSelector2, this.f5507h, this.f5508i, this.f5509j);
                break;
        }
    }
}
