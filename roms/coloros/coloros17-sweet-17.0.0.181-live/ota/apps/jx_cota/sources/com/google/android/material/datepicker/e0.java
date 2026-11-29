package com.google.android.material.datepicker;

import com.google.android.material.textfield.TextInputLayout;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f4437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f4438i;
    public final /* synthetic */ v j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ RangeDateSelector f4439k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(RangeDateSelector rangeDateSelector, String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, v vVar, int i7) {
        super(str, simpleDateFormat, textInputLayout, calendarConstraints);
        this.f4436g = i7;
        this.f4439k = rangeDateSelector;
        this.f4437h = textInputLayout2;
        this.f4438i = textInputLayout3;
        this.j = vVar;
    }

    @Override // com.google.android.material.datepicker.j
    public final void a() {
        switch (this.f4436g) {
            case 0:
                RangeDateSelector rangeDateSelector = this.f4439k;
                rangeDateSelector.d = null;
                RangeDateSelector.a(rangeDateSelector, this.f4437h, this.f4438i, this.j);
                break;
            default:
                RangeDateSelector rangeDateSelector2 = this.f4439k;
                rangeDateSelector2.f4416e = null;
                RangeDateSelector.a(rangeDateSelector2, this.f4437h, this.f4438i, this.j);
                break;
        }
    }

    @Override // com.google.android.material.datepicker.j
    public final void b(Long l2) {
        switch (this.f4436g) {
            case 0:
                RangeDateSelector rangeDateSelector = this.f4439k;
                rangeDateSelector.d = l2;
                RangeDateSelector.a(rangeDateSelector, this.f4437h, this.f4438i, this.j);
                break;
            default:
                RangeDateSelector rangeDateSelector2 = this.f4439k;
                rangeDateSelector2.f4416e = l2;
                RangeDateSelector.a(rangeDateSelector2, this.f4437h, this.f4438i, this.j);
                break;
        }
    }
}
