package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Month f5469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Month f5470b;
    public final DateValidator c;
    public final Month d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5472f;

    public interface DateValidator extends Parcelable {
        boolean e(long j2);
    }

    public CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3) {
        this.f5469a = month;
        this.f5470b = month2;
        this.d = month3;
        this.c = dateValidator;
        if (month3 != null && month.f5488a.compareTo(month3.f5488a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        this.f5472f = month.p(month2) + 1;
        this.f5471e = (month2.c - month.c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f5469a.equals(calendarConstraints.f5469a) && this.f5470b.equals(calendarConstraints.f5470b) && androidx.core.util.b.a(this.d, calendarConstraints.d) && this.c.equals(calendarConstraints.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5469a, this.f5470b, this.d, this.c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f5469a, 0);
        parcel.writeParcelable(this.f5470b, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.c, 0);
    }
}
