package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1.j0 f4425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x1.j0 f4426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.j0 f4427c;
    public final x1.j0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1.j0 f4428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x1.j0 f4429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x1.j0 f4430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4431h;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(x1.b0.A(R$attr.materialCalendarStyle, context, s.class.getCanonicalName()), R$styleable.MaterialCalendar);
        this.f4425a = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayStyle, 0));
        this.f4430g = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayInvalidStyle, 0));
        this.f4426b = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_daySelectedStyle, 0));
        this.f4427c = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_dayTodayStyle, 0));
        ColorStateList colorStateListE = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.MaterialCalendar_rangeFillColor);
        this.d = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearStyle, 0));
        this.f4428e = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearSelectedStyle, 0));
        this.f4429f = x1.j0.a(context, typedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCalendar_yearTodayStyle, 0));
        Paint paint = new Paint();
        this.f4431h = paint;
        paint.setColor(colorStateListE.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
